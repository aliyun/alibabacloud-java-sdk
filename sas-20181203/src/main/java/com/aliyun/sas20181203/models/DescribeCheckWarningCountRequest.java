// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeCheckWarningCountRequest extends TeaModel {
    /**
     * <p>The ID of the check item.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListCheckItemWarningSummary~~">ListCheckItemWarningSummary</a> operation to obtain the ID of the check item.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>926</p>
     */
    @NameInMap("CheckId")
    public Long checkId;

    /**
     * <p>The ID of the member accounts in the resource folder. This is an Alibaba Cloud account.</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The ID of the risk item.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeCheckWarningSummary~~">DescribeCheckWarningSummary</a> operation to obtain the ID of the risk item.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>43</p>
     */
    @NameInMap("RiskId")
    public Long riskId;

    /**
     * <p>The status of the check item alert.</p>
     * <ul>
     * <li><strong>1</strong>: Failed.</li>
     * <li><strong>2</strong>: Verifying.</li>
     * <li><strong>3</strong>: Passed.</li>
     * <li><strong>6</strong>: Ignored.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("Status")
    public Integer status;

    public static DescribeCheckWarningCountRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeCheckWarningCountRequest self = new DescribeCheckWarningCountRequest();
        return TeaModel.build(map, self);
    }

    public DescribeCheckWarningCountRequest setCheckId(Long checkId) {
        this.checkId = checkId;
        return this;
    }
    public Long getCheckId() {
        return this.checkId;
    }

    public DescribeCheckWarningCountRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeCheckWarningCountRequest setRiskId(Long riskId) {
        this.riskId = riskId;
        return this;
    }
    public Long getRiskId() {
        return this.riskId;
    }

    public DescribeCheckWarningCountRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

}
