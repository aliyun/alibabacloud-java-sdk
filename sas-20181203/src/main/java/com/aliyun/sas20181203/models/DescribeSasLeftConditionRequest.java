// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSasLeftConditionRequest extends TeaModel {
    /**
     * <p>The filter condition type. Valid values:</p>
     * <ul>
     * <li><strong>region</strong>: region</li>
     * <li><strong>assetType</strong>: asset type</li>
     * <li><strong>tag</strong>: asset tag</li>
     * <li><strong>clientStatus</strong>: client status</li>
     * <li><strong>os</strong>: operating system</li>
     * <li><strong>safeStatus</strong>: security risk status (baseline check, vulnerability, and security alert)</li>
     * <li><strong>groupId</strong>: asset group</li>
     * <li><strong>status</strong>: ECS instance running status</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>region</p>
     */
    @NameInMap("ConditionType")
    public String conditionType;

    /**
     * <p>The additional filter conditions. The value is a JSON string. Supported keys:</p>
     * <ul>
     * <li><strong>assetType</strong>: the asset type code.</li>
     * <li><strong>tag</strong>: the asset tag ID.</li>
     * <li><strong>safeStatus</strong>: the security risk type. Valid values: healthCheck (baseline check), vul (vulnerability), and suspicious (security alert).</li>
     * <li><strong>region</strong>: the region ID.</li>
     * <li><strong>clientStatus</strong>: the client status.</li>
     * <li><strong>groupId</strong>: the asset group ID.</li>
     * <li><strong>os</strong>: the operating system.</li>
     * <li><strong>remark</strong>: the asset remark.</li>
     * <li><strong>status</strong>: the ECS instance status.</li>
     * <li><strong>importentAssetName</strong>: the asset importance.
     * The assetType, tag, region, clientStatus, groupId, and os keys support multiple values separated by commas (,).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
     */
    @NameInMap("FilterConditions")
    public String filterConditions;

    /**
     * <p>The language type of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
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
     * <p>The source IP address of the request. You do not need to specify this parameter because the system automatically obtains it.</p>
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
