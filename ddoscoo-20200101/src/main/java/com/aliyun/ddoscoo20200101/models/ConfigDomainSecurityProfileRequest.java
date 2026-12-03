// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddoscoo20200101.models;

import com.aliyun.tea.*;

public class ConfigDomainSecurityProfileRequest extends TeaModel {
    /**
     * <p>This parameter is not used.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("Cluster")
    public String cluster;

    /**
     * <p>The configuration of the Anti-DDoS Global Mitigation Policy for website services. The structure is as follows:</p>
     * <ul>
     * <li><strong>global_rule_mode</strong>: the protection level of the global mitigation policy. Data type: String. This parameter is optional. Valid values:<ul>
     * <li><strong>weak</strong>: Loose</li>
     * <li><strong>default</strong>: Normal</li>
     * <li><strong>hard</strong>: Strict</li>
     * </ul>
     * </li>
     * <li><strong>global_rule_enable</strong>: the enabling status of the global mitigation policy. Data type: Integer. This parameter is optional. Valid values:<ul>
     * <li><strong>0</strong>: disabled</li>
     * <li><strong>1</strong>: enabled</li>
     * </ul>
     * </li>
     * </ul>
     * <p>The configuration of the custom mitigation policies and blacklist/whitelist protection policies for website services. The structure is as follows:</p>
     * <ul>
     * <li><strong>bwlist_enable</strong>: the enabling status of the blacklist/whitelist for custom mitigation policies. Data type: Integer. This parameter is optional. Valid values:<ul>
     * <li><strong>0</strong>: disabled</li>
     * <li><strong>1</strong>: enabled</li>
     * </ul>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;global_rule_mode&quot;:&quot;hard&quot;}</p>
     */
    @NameInMap("Config")
    public String config;

    /**
     * <p>The domain name of the website service.</p>
     * <blockquote>
     * <p>The domain name must be configured with a traffic forwarding rule for website services. You can call <a href="https://help.aliyun.com/document_detail/91724.html">DescribeDomains</a> to query all domain names.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example.aliyundoc.com</p>
     */
    @NameInMap("Domain")
    public String domain;

    public static ConfigDomainSecurityProfileRequest build(java.util.Map<String, ?> map) throws Exception {
        ConfigDomainSecurityProfileRequest self = new ConfigDomainSecurityProfileRequest();
        return TeaModel.build(map, self);
    }

    public ConfigDomainSecurityProfileRequest setCluster(String cluster) {
        this.cluster = cluster;
        return this;
    }
    public String getCluster() {
        return this.cluster;
    }

    public ConfigDomainSecurityProfileRequest setConfig(String config) {
        this.config = config;
        return this;
    }
    public String getConfig() {
        return this.config;
    }

    public ConfigDomainSecurityProfileRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

}
