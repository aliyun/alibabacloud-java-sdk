// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSasLeftConditionRequest extends TeaModel {
    /**
     * <p>The filter condition type. Valid values:</p>
     * <ul>
     * <li><strong>region</strong>: Region.</li>
     * <li><strong>assetType</strong>: Asset type.</li>
     * <li><strong>tag</strong>: Asset tag.</li>
     * <li><strong>clientStatus</strong>: Agent status.</li>
     * <li><strong>os</strong>: Operating system.</li>
     * <li><strong>safeStatus</strong>: Security risk status (baseline check, vulnerability, and security alert).</li>
     * <li><strong>groupId</strong>: Asset group.</li>
     * <li><strong>status</strong>: ECS instance running status.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>region</p>
     */
    @NameInMap("ConditionType")
    public String conditionType;

    /**
     * <p>The additional filter conditions. The value is a JSON-formatted string. Supported keys:</p>
     * <ul>
     * <li><strong>assetType</strong>: The asset type code.</li>
     * <li><strong>tag</strong>: The asset tag ID.</li>
     * <li><strong>safeStatus</strong>: The security risk type. Valid values: healthCheck (baseline check), vul (vulnerability), and suspicious (security alert).</li>
     * <li><strong>region</strong>: The region ID.</li>
     * <li><strong>clientStatus</strong>: The agent status.</li>
     * <li><strong>groupId</strong>: The asset group ID.</li>
     * <li><strong>os</strong>: The operating system.</li>
     * <li><strong>remark</strong>: The asset remark.</li>
     * <li><strong>status</strong>: The ECS instance status.</li>
     * <li><strong>importentAssetName</strong>: The asset importance.
     * The assetType, tag, region, clientStatus, groupId, and os parameters support multiple values, which are separated by commas (,).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
     */
    @NameInMap("FilterConditions")
    public String filterConditions;

    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The source IP address of the request. You do not need to specify this parameter. The system automatically obtains the value.</p>
     * 
     * <strong>example:</strong>
     * <p>1.2.XXX.XXX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    public static DescribeSasLeftConditionRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasLeftConditionRequest self = new DescribeSasLeftConditionRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSasLeftConditionRequest setConditionType(String conditionType) {
        this.conditionType = conditionType;
        return this;
    }
    public String getConditionType() {
        return this.conditionType;
    }

    public DescribeSasLeftConditionRequest setFilterConditions(String filterConditions) {
        this.filterConditions = filterConditions;
        return this;
    }
    public String getFilterConditions() {
        return this.filterConditions;
    }

    public DescribeSasLeftConditionRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeSasLeftConditionRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

}
