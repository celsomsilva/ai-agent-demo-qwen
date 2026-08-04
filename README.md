# AI Event Engagement Agent

AI-powered event engagement workflow that qualifies leads, automates pre-event and post-event communication, enriches lead profiles using a local Large Language Model (LLM), and schedules follow-up meetings.

This project combines Java, Gradle, SQLite persistence, business workflow automation, and a local LLM served through an OpenAI-compatible API using `llama.cpp`.

---

## Overview

This project simulates the lifecycle of a lead captured through an event campaign.

The workflow includes:

- Lead Capture
- Lead Qualification
- SQLite Persistence
- Pre-Event Communication
- Event Participation
- Post-Event Follow-Up
- Meeting Scheduling
- AI-Based Lead Enrichment
- Personalized Message Generation

The LLM is used locally. No paid cloud LLM API is required.

---

## Repository Layout

```
ai-agent-demo-qwen/

  README.md
  LICENSE
  build.gradle
  settings.gradle

  run-qwen-llamaserver.sh

  docs/

    architecture.png
    printscreen1.png
    printscreen2.png
    printscreen3.png
    sample-output.txt
    case-solution.md

  src/

    main/

      java/

        com/
          celso/
            agentdemo/

              AgentDemo.java
              DatabaseManager.java

              Lead.java
              LeadQualification.java
              LeadStatus.java

              Interaction.java
              Event.java
              Meeting.java

              PreEventWorkflow.java
              PostEventWorkflow.java

              PromptBuilder.java
              Message.java
              LLM.java

    test/

      java/

        com/
          celso/
            agentdemo/

              EventTest.java
              InteractionTest.java
              LeadQualificationTest.java
              LeadStatusTest.java
              LeadTest.java
              MeetingTest.java
              MessageTest.java
              PromptBuilderTest.java
```


---

## Architecture

```
Landing Page -> Lead Capture -> Lead Qualification -> SQLite Database -> 
-> Pre-Event Workflow -> Event -> Post-Event Workflow -> Meeting Scheduling ->
-> LLM Enrichment -> Personalized Communication
```

AI Integration Flow:

```
Java Application -> PromptBuilder -> LLM Client -> 
-> http://localhost:8080/v1/chat/completions -> llama-server -> 
-> Qwen2.5-1.5B-Instruct  -> Generated Response  -> 
-> Lead Enrichment / Personalized Message
```



Database Schema:


```
Lead
  id
  name
  role
  company
  companySize
  qualification
  status

Interaction
  id
  leadId
  type
  message
  timestamp

Meeting
  id
  leadId
  dateTime
  status
  
```




The Java application communicates with the local LLM through an OpenAI-compatible HTTP endpoint exposed by `llama-server`.


```mermaid
flowchart LR
    A[Java Application]
    B[Local HTTP Client]
    C["OpenAI-compatible API<br/>http://localhost:8080/v1/chat/completions"]
    D["llama-server (llama.cpp)"]
    E["Qwen2.5 GGUF Model"]

    A --> B --> C --> D --> E
```


---

## Requirements

- Ubuntu Linux or compatible Linux distribution
- Java 17+
- Gradle or the included Gradle wrapper
- Python 3
- pip
- Hugging Face CLI
- llama.cpp precompiled Linux x64 release
- Qwen2.5-1.5B-Instruct GGUF model

---

## Security

This project is intended for learning purposes.

When running local LLMs or AI agents, consider following these security best practices:

- Run the application from a dedicated **non-administrator** user account.
- On Linux, avoid adding this user to the `sudo` group.
- On Windows, use a dedicated **Standard (non-administrator)** account.
- Prefer running the LLM server inside a Docker container or Virtual Machine whenever possible.
- Only download models and binaries from trusted sources.

Running agents with the principle of least privilege helps reduce the impact of software bugs, prompt injection attacks, or malicious code execution.

### Example

An AI agent is designed to perform file management tasks.

If the agent misinterprets a request because of a software bug, prompt injection, or an unexpected model response, it may attempt operations beyond what was intended.

**Administrator account**

```
Agent permissions:
✓ System files
✓ User files
✓ Configuration files
```

**Dedicated non-administrator account**

```
Agent permissions:
✗ System files
✓ Files owned by the dedicated account
✗ Other users' files
```

Using a dedicated non-administrator account limits the impact of mistakes by restricting what the agent is allowed to access.


### Optional: Run the LLM in Docker

Instead of running the model directly on the host operating system, you may choose to run your LLM server inside a Docker container.

This provides an additional isolation layer and makes environment management easier.

```
Host -> Java Agent / Docker -> LLM Server
```

The Java application communicates with the LLM through its OpenAI-compatible HTTP API exactly as before.

---

## 1. Install Java and Basic Tools

```bash
sudo apt update
sudo apt install -y openjdk-17-jdk python3 python3-pip curl tar
```

Verify Java:

```bash
java -version
```

Expected: Java 17 or higher.

---

## 2. Install Hugging Face CLI

Install the Hugging Face command line tools:

```bash
pip install -U "huggingface_hub[cli]"
```

Depending on your environment, the command may also be:

```bash
pip3 install -U "huggingface_hub[cli]"
```

Verify the installation:

```bash
huggingface-cli --help
```

or:

```bash
hf --help
```

If the command is installed in the local user directory, you may see something like:


/home/your-user/.local/bin/hf


If the command is not found, add the local bin directory to your PATH:

```bash
export PATH="$HOME/.local/bin:$PATH"
```

To make it permanent:

```bash
echo 'export PATH="$HOME/.local/bin:$PATH"' >> ~/.bashrc
source ~/.bashrc
```

---

## 3. Download Qwen2.5 GGUF Model

Create a local directory for models:

```bash
mkdir -p ~/models
```

Download the GGUF model used in this project:

```bash
huggingface-cli download \
  Qwen/Qwen2.5-1.5B-Instruct-GGUF \
  qwen2.5-1.5b-instruct-q5_k_m.gguf \
  --local-dir ~/models \
  --local-dir-use-symlinks False
```

Verify that the model was downloaded:

```bash
ls ~/models
```

Expected file:


qwen2.5-1.5b-instruct-q5_k_m.gguf


This is the model file used by the local `llama-server`.

---

## 4. Download llama.cpp

This project uses `llama.cpp` only as the local inference runtime.

Download a precompiled Linux x64 release from the official llama.cpp releases page:


https://github.com/ggml-org/llama.cpp/releases


Example file tested:


llama-b9490-bin-ubuntu-x64.tar.gz


The exact build number may change over time. Any recent Linux x64 precompiled release containing `llama-server` should work.

Go to your Downloads directory:

```bash
cd ~/Downloads
```

Extract the downloaded file:

```bash
tar -xzf llama-b9490-bin-ubuntu-x64.tar.gz
```

If you downloaded another build, replace the filename accordingly:

```bash
tar -xzf llama-bXXXX-bin-ubuntu-x64.tar.gz
```

Enter the extracted directory:

```bash
cd llama-b9490
```

or, depending on the release structure:

```bash
cd llama-bXXXX
```

Verify that `llama-server` exists:

```bash
ls
```

Expected important files:


llama-server
llama-cli
llama-run
libllama.so
libggml.so


Test the executable:

```bash
./llama-server --help
```

---

## 5. Create the Qwen Server Script

Inside the extracted `llama.cpp` directory, create a script named:


run_qwenllama.sh


Example:

```bash
nano run_qwenllama.sh
```

Paste:

```bash
#!/bin/bash

./llama-server \
  --model ~/models/qwen2.5-1.5b-instruct-q5_k_m.gguf \
  --port 8080 \
  --ctx-size 2048 \
  --threads 4 \
  --temp 0.2
```

Save the file and make it executable:

```bash
chmod +x run_qwenllama.sh
```

Run the server:

```bash
./run_qwenllama.sh
```

The server should start on:


http://localhost:8080


Keep this terminal open while running the Java application.

---

## 6. Test the Local LLM Server

Open another terminal and test the server:

```bash
curl http://localhost:8080/v1/models
```

You should receive a JSON response from the local server.

You can also test a chat completion:

```bash
curl http://localhost:8080/v1/chat/completions \
  -H "Content-Type: application/json" \
  -d '{
    "model": "local-qwen",
    "messages": [
      {
        "role": "user",
        "content": "Say hello in one short sentence."
      }
    ],
    "temperature": 0.2
  }'
```

If the server returns a generated answer, the local LLM is working.

---

## 7. Project Directory Example

Example local setup:


~/Downloads/llama-b9490
llama-server
llama-cli
run_qwenllama.sh

~/models
qwen2.5-1.5b-instruct-q5_k_m.gguf

~/githubReps/ai-agent-demo
build.gradle
settings.gradle
src
gradlew
README.md


The important point is:

- `llama-server` runs from the llama.cpp directory.
- The Qwen GGUF file stays in `~/models`.
- The Java project connects to `http://localhost:8080`.

---

## 8. Running the Java Application

Open a new terminal and enter the project directory:

```bash
cd ~/githubReps/ai-agent-demo
```

Build the project:

```bash
./gradlew build
```

Run the tests:

```bash
./gradlew test
```

Run the application:

```bash
./gradlew run
```

---

## 9. Expected Execution Flow

When the local LLM server is running and the Java application is executed with:

```bash
./gradlew run
```

the application should execute the simulated event engagement workflow.

The expected flow is similar to:

```
Lead captured -> Lead qualified -> Lead persisted in SQLite -> 

-> Pre-event communication generated -> Event participation simulated ->

-> Post-event follow-up generated -> Meeting scheduling simulated -> 

-> Lead profile enriched with local LLM  -> Personalized message generated ->

-> Workflow completed
```


The exact output may vary depending on the current implementation and the model response, but the application should complete without connection errors.

---

## 10. Troubleshooting

### Problem: `huggingface-cli: command not found`

Check if the command was installed in the local user directory:

```bash
which hf
which huggingface-cli
```

If needed:

```bash
export PATH="$HOME/.local/bin:$PATH"
```

---

### Problem: `llama-server: No such file or directory`

Make sure you are inside the extracted llama.cpp directory:

```bash
pwd
ls
```

The directory must contain:


llama-server


---

### Problem: Model file not found

Check if the model exists:

```bash
ls ~/models
```

Expected:


qwen2.5-1.5b-instruct-q5_k_m.gguf


If the file is somewhere else, either move it to `~/models` or update the script:

```bash
--model /path/to/qwen2.5-1.5b-instruct-q5_k_m.gguf
```

---

### Problem: Java application cannot connect to the LLM

Make sure the LLM server is running:

```bash
curl http://localhost:8080/v1/models
```

If this fails, start the server again:

```bash
cd ~/Downloads/llama-b9490
./run_qwenllama.sh
```

---

### Problem: Port 8080 already in use

Find the process:

```bash
lsof -i :8080
```

Stop it or change the port in the script and in the Java application configuration.

---

## 11. Notes About Models

This project was tested with:


Qwen2.5-1.5B-Instruct GGUF
qwen2.5-1.5b-instruct-q5_k_m.gguf


Other local GGUF instruction models may also work, but outputs may vary.

Example alternative model that may exist in the local model directory:


tinyllama-1.1b-chat-v1.0.Q4_K_M.gguf


For this project, Qwen2.5 is preferred because it generally provides better instruction-following behavior than very small older models.

---

## 12. Main Commands Summary

Install Hugging Face CLI:

```bash
pip install -U "huggingface_hub[cli]"
```

Download Qwen:

```bash
huggingface-cli download \
  Qwen/Qwen2.5-1.5B-Instruct-GGUF \
  qwen2.5-1.5b-instruct-q5_k_m.gguf \
  --local-dir ~/models \
  --local-dir-use-symlinks False
```

Download and extract llama.cpp:

```bash
cd ~/Downloads
tar -xzf llama-b9490-bin-ubuntu-x64.tar.gz
cd llama-b9490
```

Run Qwen with llama-server:

```bash
./run_qwenllama.sh
```

Run the Java project:

```bash
cd ~/githubReps/ai-agent-demo
./gradlew build
./gradlew test
./gradlew run
```
---

## Author

This project was developed by an engineer and data scientist with a background in:

* Postgraduate degree in **Data Science and Analytics (USP)**
* Bachelor of **Science in Electrical and Computer Engineering (UERJ)**
* Special interest in statistical models, interpretability, and applied AI
* Strong interest in algorithmic reasoning, correctness, and performance evaluation

---

## Contact

* [LinkedIn](https://linkedin.com/in/celso-m-silva)
* Or open an [issue](https://github.com/celsomsilva/ai-agent-demo-qwen/issues)
