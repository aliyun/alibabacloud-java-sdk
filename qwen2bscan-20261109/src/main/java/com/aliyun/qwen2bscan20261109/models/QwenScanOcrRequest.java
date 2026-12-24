// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwen2bscan20261109.models;

import com.aliyun.tea.*;

public class QwenScanOcrRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAusB9Y9Z4xkAAAAASUVORK5CYII=</p>
     */
    @NameInMap("dataBase64")
    public String dataBase64;

    /**
     * <strong>example:</strong>
     * <p>image</p>
     */
    @NameInMap("dataType")
    public String dataType;

    /**
     * <strong>example:</strong>
     * <p><a href="https://example.com/images/sample.png">https://example.com/images/sample.png</a></p>
     */
    @NameInMap("dataUrl")
    public String dataUrl;

    /**
     * <strong>example:</strong>
     * <p>{&quot;function_option&quot;:&quot;RecognizeGeneralDocument&quot;}</p>
     */
    @NameInMap("inputConfigs")
    public String inputConfigs;

    /**
     * <strong>example:</strong>
     * <p>ocr</p>
     */
    @NameInMap("serviceOption")
    public String serviceOption;

    public static QwenScanOcrRequest build(java.util.Map<String, ?> map) throws Exception {
        QwenScanOcrRequest self = new QwenScanOcrRequest();
        return TeaModel.build(map, self);
    }

    public QwenScanOcrRequest setDataBase64(String dataBase64) {
        this.dataBase64 = dataBase64;
        return this;
    }
    public String getDataBase64() {
        return this.dataBase64;
    }

    public QwenScanOcrRequest setDataType(String dataType) {
        this.dataType = dataType;
        return this;
    }
    public String getDataType() {
        return this.dataType;
    }

    public QwenScanOcrRequest setDataUrl(String dataUrl) {
        this.dataUrl = dataUrl;
        return this;
    }
    public String getDataUrl() {
        return this.dataUrl;
    }

    public QwenScanOcrRequest setInputConfigs(String inputConfigs) {
        this.inputConfigs = inputConfigs;
        return this;
    }
    public String getInputConfigs() {
        return this.inputConfigs;
    }

    public QwenScanOcrRequest setServiceOption(String serviceOption) {
        this.serviceOption = serviceOption;
        return this;
    }
    public String getServiceOption() {
        return this.serviceOption;
    }

}
