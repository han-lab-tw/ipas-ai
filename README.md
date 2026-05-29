# ipas-ai
```mermaid

sequenceDiagram
    autonumber
    actor Engineer as 運維工程師 / PM
    participant Linux as 邊緣端: Linux主機(手提箱)
    participant Phone as 三星受測手機
    participant TS as 網路層: Tailscale安全通道
    participant SB as 中樞層: Java Spring Boot
    participant DB as 數據層: 異質資料庫 (SQLite/GCP)
    participant Gemini as AI 層: Gemini API
    participant Jira as 企業層: Jira 系統

    %% 階段一：自動化測試與數據採集
    Note over Engineer, Phone: 【 階段一：邊緣端自動化測試與數據採集 】
    Engineer->>Linux: 1. 啟動測試計畫 (支援地端/雲端雙模切換)
    activate Linux
    
    loop 100次硬體壓力測試 (Python 衝鋒並行調度)
        Linux->>Phone: 2. 發送並行 ADB 測試指令
        Phone-->>Linux: 3. 回傳硬體狀態 (溫度/電量/燈光)
        
        alt [模式 A：地端隔離一體機 (Profile = local)]
            Linux->>DB: 4a. Spring Boot 調度本地 SQLite 寫入
        else [模式 B：GCP 雲端協同 (Profile = gcp)]
            Linux->>TS: 4b. 透過安全隧道傳送 JSON 數據
            TS->>SB: 5b. 觸發 HTTP POST /api/telemetry
            SB->>DB: 6b. HikariCP 連線池寫入 GCP Cloud SQL
        end
    end

    %% 階段二：AI 根因診斷與自動派單
    rect rgb(240, 248, 255)
        Note over Linux, Jira: 【 階段二：AI 智慧診斷與企業流程導入 】
        Note over Linux, Phone: ⚡ 偵測到第 73 次測試異常 (手機黑屏死機)
        Linux->>Linux: 7. 自動撈取並打包底層 Logcat 日誌
        Linux->>Gemini: 8. Python 傳送巨大 Log + 繁體中文分析 Prompt
        activate Gemini
        Gemini-->>Linux: 9. 回傳專家級 Bug 分析報告與修復建議
        deactivate Gemini
        
        Linux->>TS: 10. 將診斷報告打包為 JSON 發送
        TS->>SB: 11. 傳遞至 Java Spring Boot 後端中樞
        activate SB
        SB-->>Linux: 12. 瞬間秒回 HTTP 202 (非同步通訊、前線不阻塞)
        
        SB->>Jira: 13. Spring Boot 調用 REST API 自動建立 Bug 缺陷單
        SB->>Jira: 14. 自動將 Gemini 診斷報告與資安權限寫入工單評論
        deactivate SB
    end
    deactivate Linux

    %% 階段三：跨平台戰情室可視化
    Note over Engineer, SB: 【 階段三：跨平台全網頁戰情室可視化 】
    Engineer->>SB: 15. 使用 iPad/電腦瀏覽器連線 Web Dashboard
    activate SB
    SB->>DB: 16. 撈取 100 級高併發測試數據與 AI 報告
    DB-->>SB: 17. 回傳結構化數據 (Spring Data JPA 強型別檢查)
    SB-->>Engineer: 18. 渲染響應式網頁圖表 (經由 Spring Security 驗證)
    deactivate SB
