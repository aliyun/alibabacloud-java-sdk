// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSuspiciousOverallConfigRequest extends TeaModel {
    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1766185894104675</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>39.161.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <p>The switch type. Valid values:</p>
     * <ul>
     * <li><strong>auto_breaking</strong>: Anti-virus.</li>
     * <li><strong>ransomware_breaking</strong>: Anti-ransomware (decoy capture).</li>
     * <li><strong>webshell_cloud_breaking</strong>: Web shell connection defense.</li>
     * <li><strong>alinet</strong>: Malicious network behavior defense.</li>
     * <li><strong>k8s_log_analysis</strong>: Container K8s threat detection.</li>
     * <li><strong>alisecguard</strong>: Client self-protection defense mode.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>auto_breaking</p>
     */
    @NameInMap("Type")
    public String type;

    public static DescribeSuspiciousOverallConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSuspiciousOverallConfigRequest self = new DescribeSuspiciousOverallConfigRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSuspiciousOverallConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeSuspiciousOverallConfigRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public DescribeSuspiciousOverallConfigRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
