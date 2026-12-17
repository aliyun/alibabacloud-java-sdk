// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeAiBomSummaryRequest extends TeaModel {
    /**
     * <p>The business type. Valid values:</p>
     * <ul>
     * <li><strong>ai_bom</strong>: AI Bill of Materials.</li>
     * <li><strong>ai_bom_risk</strong>: AI asset risk trend.</li>
     * <li><strong>secret_key</strong>: Key asset.</li>
     * <li><strong>exposure</strong>: Exposed asset. The match is case-insensitive. Invalid values are processed as ai_bom.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ai_bom</p>
     */
    @NameInMap("BizType")
    public String bizType;

    /**
     * <p>The end time of the query. The value is a UNIX timestamp in milliseconds. This parameter is required when BizType is set to ai_bom_risk. The interval between StartTime and EndTime must not exceed 20 data points per day, and you can query data for up to the last 8 days.</p>
     * 
     * <strong>example:</strong>
     * <p>1657331224669</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The extended parameter. This parameter is required when BizType is set to secret_key.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs</p>
     */
    @NameInMap("Extend")
    public String extend;

    /**
     * <p>Specifies the language for requests and responses. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The start time of the query. The value is a UNIX timestamp in milliseconds. This parameter is required when BizType is set to ai_bom_risk.</p>
     * 
     * <strong>example:</strong>
     * <p>1657244824669</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static DescribeAiBomSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAiBomSummaryRequest self = new DescribeAiBomSummaryRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAiBomSummaryRequest setBizType(String bizType) {
        this.bizType = bizType;
        return this;
    }
    public String getBizType() {
        return this.bizType;
    }

    public DescribeAiBomSummaryRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public DescribeAiBomSummaryRequest setExtend(String extend) {
        this.extend = extend;
        return this;
    }
    public String getExtend() {
        return this.extend;
    }

    public DescribeAiBomSummaryRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeAiBomSummaryRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
