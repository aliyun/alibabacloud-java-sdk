// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class WatermarkSpec extends TeaModel {
    /**
     * <p>The column for the event time property.</p>
     * 
     * <strong>example:</strong>
     * <p>time</p>
     */
    @NameInMap("column")
    public String column;

    /**
     * <p>The watermark expression.</p>
     * 
     * <strong>example:</strong>
     * <p>INTERVAL &quot;5&quot; SECOND</p>
     */
    @NameInMap("watermarkExpression")
    public String watermarkExpression;

    /**
     * <p>The watermark type.</p>
     * 
     * <strong>example:</strong>
     * <p>PERIODIC</p>
     */
    @NameInMap("watermarkType")
    public String watermarkType;

    public static WatermarkSpec build(java.util.Map<String, ?> map) throws Exception {
        WatermarkSpec self = new WatermarkSpec();
        return TeaModel.build(map, self);
    }

    public WatermarkSpec setColumn(String column) {
        this.column = column;
        return this;
    }
    public String getColumn() {
        return this.column;
    }

    public WatermarkSpec setWatermarkExpression(String watermarkExpression) {
        this.watermarkExpression = watermarkExpression;
        return this;
    }
    public String getWatermarkExpression() {
        return this.watermarkExpression;
    }

    public WatermarkSpec setWatermarkType(String watermarkType) {
        this.watermarkType = watermarkType;
        return this;
    }
    public String getWatermarkType() {
        return this.watermarkType;
    }

}
