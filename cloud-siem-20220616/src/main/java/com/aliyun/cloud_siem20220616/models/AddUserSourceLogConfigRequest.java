// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20220616.models;

import com.aliyun.tea.*;

public class AddUserSourceLogConfigRequest extends TeaModel {
    /**
     * <p>Specifies the ingestion action. Valid values:</p>
     * <ul>
     * <li>-1: Deletes the ingestion.</li>
     * <li>0: Adds the ingestion.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Deleted")
    public Integer deleted;

    /**
     * <p>The detailed Simple Log Service (SLS) information for log ingestion.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai.siem-project.siem-logstore</p>
     */
    @NameInMap("DisPlayLine")
    public String disPlayLine;

    /**
     * <p>The region where the data management center of Threat Analysis is located. Select the region of the management center based on the region of your assets. Valid values:</p>
     * <ul>
     * <li>cn-hangzhou: The assets are located in the Chinese mainland and Hong Kong (China).</li>
     * <li>ap-southeast-1: The assets are located outside China.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The log code.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud_siem_aegis_proc</p>
     */
    @NameInMap("SourceLogCode")
    public String sourceLogCode;

    /**
     * <p>The detailed Simple Log Service (SLS) information for log ingestion in JSON format.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;project&quot;:&quot;wafnew-project-1335759343513432-cn-hangzhou&quot;,&quot;logStore&quot;:&quot;wafnew-logstore&quot;,&quot;regionCode&quot;:&quot;cn-hangzhou&quot;,&quot;prodCode&quot;:&quot;waf&quot;}</p>
     */
    @NameInMap("SourceLogInfo")
    public String sourceLogInfo;

    /**
     * <p>The product code.</p>
     * 
     * <strong>example:</strong>
     * <p>sas</p>
     */
    @NameInMap("SourceProdCode")
    public String sourceProdCode;

    /**
     * <p>The Alibaba Cloud account ID for log ingestion.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123XXXXXX</p>
     */
    @NameInMap("SubUserId")
    public Long subUserId;

    public static AddUserSourceLogConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        AddUserSourceLogConfigRequest self = new AddUserSourceLogConfigRequest();
        return TeaModel.build(map, self);
    }

    public AddUserSourceLogConfigRequest setDeleted(Integer deleted) {
        this.deleted = deleted;
        return this;
    }
    public Integer getDeleted() {
        return this.deleted;
    }

    public AddUserSourceLogConfigRequest setDisPlayLine(String disPlayLine) {
        this.disPlayLine = disPlayLine;
        return this;
    }
    public String getDisPlayLine() {
        return this.disPlayLine;
    }

    public AddUserSourceLogConfigRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public AddUserSourceLogConfigRequest setSourceLogCode(String sourceLogCode) {
        this.sourceLogCode = sourceLogCode;
        return this;
    }
    public String getSourceLogCode() {
        return this.sourceLogCode;
    }

    public AddUserSourceLogConfigRequest setSourceLogInfo(String sourceLogInfo) {
        this.sourceLogInfo = sourceLogInfo;
        return this;
    }
    public String getSourceLogInfo() {
        return this.sourceLogInfo;
    }

    public AddUserSourceLogConfigRequest setSourceProdCode(String sourceProdCode) {
        this.sourceProdCode = sourceProdCode;
        return this;
    }
    public String getSourceProdCode() {
        return this.sourceProdCode;
    }

    public AddUserSourceLogConfigRequest setSubUserId(Long subUserId) {
        this.subUserId = subUserId;
        return this;
    }
    public Long getSubUserId() {
        return this.subUserId;
    }

}
