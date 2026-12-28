// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GenerateDynamicDictRequest extends TeaModel {
    /**
     * <p>The custom keywords for weak passwords.</p>
     * 
     * <strong>example:</strong>
     * <p>Admin</p>
     */
    @NameInMap("ArgKeywords")
    public String argKeywords;

    /**
     * <p>The custom domain names for weak passwords.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://www.aliyun.com">https://www.aliyun.com</a></p>
     */
    @NameInMap("Domains")
    public String domains;

    /**
     * <p>The custom company names for weak passwords.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba</p>
     */
    @NameInMap("Names")
    public String names;

    /**
     * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder. You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>58.248.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    public static GenerateDynamicDictRequest build(java.util.Map<String, ?> map) throws Exception {
        GenerateDynamicDictRequest self = new GenerateDynamicDictRequest();
        return TeaModel.build(map, self);
    }

    public GenerateDynamicDictRequest setArgKeywords(String argKeywords) {
        this.argKeywords = argKeywords;
        return this;
    }
    public String getArgKeywords() {
        return this.argKeywords;
    }

    public GenerateDynamicDictRequest setDomains(String domains) {
        this.domains = domains;
        return this;
    }
    public String getDomains() {
        return this.domains;
    }

    public GenerateDynamicDictRequest setNames(String names) {
        this.names = names;
        return this;
    }
    public String getNames() {
        return this.names;
    }

    public GenerateDynamicDictRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GenerateDynamicDictRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

}
