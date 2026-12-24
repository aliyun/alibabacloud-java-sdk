// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeCheckFixDetailsRequest extends TeaModel {
    /**
     * <p>The IDs of the check items.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeRiskType~~">DescribeRiskType</a> operation to retrieve the check item IDs.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>58</p>
     */
    @NameInMap("CheckIds")
    public String checkIds;

    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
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

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The ID of the baseline.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/116179.html">DescribeCheckWarningSummary</a> operation to retrieve the baseline ID.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>51</p>
     */
    @NameInMap("RiskId")
    public Long riskId;

    public static DescribeCheckFixDetailsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeCheckFixDetailsRequest self = new DescribeCheckFixDetailsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeCheckFixDetailsRequest setCheckIds(String checkIds) {
        this.checkIds = checkIds;
        return this;
    }
    public String getCheckIds() {
        return this.checkIds;
    }

    public DescribeCheckFixDetailsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeCheckFixDetailsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeCheckFixDetailsRequest setRiskId(Long riskId) {
        this.riskId = riskId;
        return this;
    }
    public Long getRiskId() {
        return this.riskId;
    }

}
