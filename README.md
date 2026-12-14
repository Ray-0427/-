# 溫度換算

使用 JavaFX 與 Maven 製作的攝氏／華氏雙向轉換小工具。

## 功能

- 將攝氏轉換為華氏，或將華氏轉換為攝氏。
- 輸入非數值或非有限數值時顯示錯誤提示。
- 以 `GridPane` 排列介面，計算邏輯放在獨立的 `TemperatureConverter` 類別。
- 使用 `src/main/resources/css/style.css` 設定外觀。

## 執行方式

需要安裝 JDK 11 與 Maven。在專案根目錄執行：

```shell
mvn clean javafx:run
```

攝氏轉華氏公式：`°F = °C × 9 / 5 + 32`  
華氏轉攝氏公式：`°C = (°F - 32) × 5 / 9`
