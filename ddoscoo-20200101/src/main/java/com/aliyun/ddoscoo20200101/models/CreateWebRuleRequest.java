// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddoscoo20200101.models;

import com.aliyun.tea.*;

public class CreateWebRuleRequest extends TeaModel {
    /**
     * <p>The protection ID to be associated. This parameter applies to scenarios where other cloud services, such as Object Storage Service (OSS), are integrated with Anti-DDoS Pro and Anti-DDoS Premium.</p>
     * <blockquote>
     * <p>This parameter is in internal testing. Do not use it for now.</p>
     * </blockquote>
     * <p>Example: If your OSS service is integrated with Anti-DDoS Pro and Anti-DDoS Premium, Anti-DDoS Pro and Anti-DDoS Premium allocates an IP resource pool to the OSS production account. Each IP resource corresponds to a unique protection ID. A protection ID is a CNAME address that is parsed to the corresponding IP Address of Anti-DDoS Proxy instance by default. Protection IDs, which are CNAME addresses, can be parsed to reuse the same IP address for flexible scheduling.</p>
     * <blockquote>
     * <p>You cannot specify both <strong>InstanceIds</strong> and <strong>DefenseId</strong> at the same time.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>testid</p>
     */
    @NameInMap("DefenseId")
    public String defenseId;

    /**
     * <p>The domain name of the website that you want to add to Anti-DDoS Pro and Anti-DDoS Premium for protection.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example.aliyundoc.com</p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>The advanced HTTPS settings. These settings take effect only when the website protocol type supports HTTPS, which means <strong>ProxyType</strong> includes <strong>https</strong>. The value is a string that represents a JSON struct. The JSON struct contains the following fields:</p>
     * <ul>
     * <li><p><strong>Http2https</strong>: Integer | Optional | Specifies whether to enable the forcible redirect feature for HTTPS. Valid values: <strong>0</strong> (disabled) and <strong>1</strong> (enabled). Default value: <strong>0</strong>.</p>
     * <p>  This setting applies when your website supports both HTTP and HTTPS. After you enable this setting, all HTTP requests are forcibly redirected to HTTPS requests, and the default redirect port is 443.</p>
     * </li>
     * <li><p><strong>Https2http</strong>: Integer | Optional | Specifies whether to enable the HTTP back-to-origin feature. Valid values: <strong>0</strong> (disabled) and <strong>1</strong> (enabled). Default value: <strong>0</strong>.</p>
     * <p>  This setting applies when your website does not support HTTPS back-to-origin. After you enable this setting, all HTTPS requests are forwarded to the origin server over HTTP (WebSocket requests are forwarded over WebSocket), and the default back-to-origin port is 80.</p>
     * </li>
     * <li><p><strong>Http2</strong>: Integer | Optional | Specifies whether to enable HTTP/2. Valid values: <strong>0</strong> (disabled) and <strong>1</strong> (enabled). Default value: <strong>0</strong>.</p>
     * <p>  After you enable this setting, the protocol version is HTTP/2.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Http2&quot;:1,&quot;Http2https&quot;:1,&quot;Https2http&quot;:1}</p>
     */
    @NameInMap("HttpsExt")
    public String httpsExt;

    /**
     * <p>The IDs of the Anti-DDoS Pro or Anti-DDoS Premium instances to be associated.</p>
     */
    @NameInMap("InstanceIds")
    public java.util.List<String> instanceIds;

    /**
     * <p>The ID of the resource group to which the Anti-DDoS Pro or Anti-DDoS Premium instance belongs in Resource Management. Default value: null, which indicates the default resource group.</p>
     * <p>For more information about resource groups, see <a href="https://help.aliyun.com/document_detail/94485.html">Create a resource group</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm2pz25js****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The address type of the origin server. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: the IP address of the origin server.</li>
     * <li><strong>1</strong>: the domain name of the origin server. This value is typically used when other proxy services, such as WAF, are deployed between the origin server and Anti-DDoS Pro or Anti-DDoS Premium. It specifically refers to the redirect address of the proxy service, such as the CNAME address of WAF.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("RsType")
    public Integer rsType;

    /**
     * <p>The detailed configuration of the forwarding rule for website services. The value is a string that represents a JSON array. Each element in the JSON array is a JSON struct that contains the following fields:</p>
     * <ul>
     * <li><p><strong>ProxyRules</strong>: JSON array | Required | The information about the origin server, including the port number and server address. Each element in the array is a JSON struct that contains the following fields:</p>
     * <ul>
     * <li><strong>ProxyPort</strong>: Integer | Required | The port number corresponding to the protocol.</li>
     * <li><strong>RealServers</strong>: String array | Required | The server addresses.</li>
     * </ul>
     * </li>
     * <li><p><strong>ProxyType</strong>: String | Required | The protocol type of the website. Valid values: <strong>http</strong>, <strong>https</strong>, <strong>websocket</strong>, and <strong>websockets</strong>.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;ProxyRules&quot;:[{&quot;ProxyPort&quot;:443,&quot;RealServers&quot;:[&quot;192.1.XX.XX&quot;]}],&quot;ProxyType&quot;:&quot;https&quot;}]</p>
     */
    @NameInMap("Rules")
    public String rules;

    public static CreateWebRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateWebRuleRequest self = new CreateWebRuleRequest();
        return TeaModel.build(map, self);
    }

    public CreateWebRuleRequest setDefenseId(String defenseId) {
        this.defenseId = defenseId;
        return this;
    }
    public String getDefenseId() {
        return this.defenseId;
    }

    public CreateWebRuleRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public CreateWebRuleRequest setHttpsExt(String httpsExt) {
        this.httpsExt = httpsExt;
        return this;
    }
    public String getHttpsExt() {
        return this.httpsExt;
    }

    public CreateWebRuleRequest setInstanceIds(java.util.List<String> instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
    }

    public CreateWebRuleRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateWebRuleRequest setRsType(Integer rsType) {
        this.rsType = rsType;
        return this;
    }
    public Integer getRsType() {
        return this.rsType;
    }

    public CreateWebRuleRequest setRules(String rules) {
        this.rules = rules;
        return this;
    }
    public String getRules() {
        return this.rules;
    }

}
