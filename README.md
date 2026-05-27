# ipas-ai
```mermaid
sequenceDiagram
    autonumber
    actor Engineer as 工程師(工作電腦)
    participant GH as GitHub
    participant Linux as Linux測試主機(手提箱)
    participant Phone as 三星受測手機
    participant DB as SQLite資料庫
    participant Jira as Jira系統
    participant Gemini as Gemini AI

    Engineer->>GH: Commit & Push 測試程式 (Test Code)
    GH->>Linux: 觸發自動化測試 (經由 Tailscale 通道)
    
    loop 100次硬體壓力測試
        Linux->>Phone: 發送並行 ADB 測試指令
        Phone-->>Linux: 回傳硬體狀態 (溫度/電量/燈光)
        Linux->>DB: 即時 Insert 測試數據
    end

    Note over Linux, Phone: 偵測到第 73 次測試異常 (手機黑屏死機)
    Linux->>Linux: 自動撈取並打包底層 Logcat 日誌
    Linux->>Gemini: 透過熱點網路傳送巨大 Log + 分析 Prompt
    Gemini-->>Linux: 回傳專家級 Bug 分析報告與修復建議
    
    Linux->>Jira: 調用 REST API 自動建立 Bug 缺陷單
    Linux->>Jira: 自動將 Gemini 的分析報告寫入該單的評論 (Comment)
    
    Note over Engineer, Jira: Demo 結束：工程師在工作電腦查看 DB 數據與 Jira 看板
