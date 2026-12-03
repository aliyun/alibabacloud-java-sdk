// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddoscoo20200101.models;

import com.aliyun.tea.*;

public class ModifyWebRuleRequest extends TeaModel {
    /**
     * <p>The domain name of the website service.</p>
     * <blockquote>
     * <p>The domain name must have forwarding rules configured. You can call <a href="https://help.aliyun.com/document_detail/91724.html">DescribeDomains</a> to query all domain names that have forwarding rules configured.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.aliyun.com">www.aliyun.com</a></p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>The advanced HTTPS settings. These settings take effect only when the website protocol type supports HTTPS (<strong>ProxyType</strong> includes <strong>https</strong>). The value is a JSON struct converted to a string. The JSON struct contains the following fields:</p>
     * <ul>
     * <li><p><strong>Http2https</strong>: Integer | Optional | Specifies whether to enable the force redirect feature for HTTPS. Valid values: <strong>0</strong> (disable) and <strong>1</strong> (enable). Default value: <strong>0</strong>.</p>
     * <p>  This setting applies when your website supports both HTTP and HTTPS. After you enable this setting, all HTTP requests are forcibly redirected to HTTPS, and the default redirect port is 443.</p>
     * </li>
     * <li><p><strong>Https2http</strong>: Integer | Optional | Specifies whether to enable back-to-origin over HTTP. Valid values: <strong>0</strong> (disable) and <strong>1</strong> (enable). Default value: <strong>0</strong>.</p>
     * <p>  This setting applies when your website does not support back-to-origin over HTTPS. After you enable this setting, all HTTPS requests are forwarded to the origin server over HTTP (WebSocket requests are forwarded over WebSocket), and the default back-to-origin port is 80.</p>
     * </li>
     * <li><p><strong>Http2</strong>: Integer | Optional | Specifies whether to enable HTTP/2. Valid values: <strong>0</strong> (disable) and <strong>1</strong> (enable). Default value: <strong>0</strong>.</p>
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
     * <p>The IDs of the Anti-DDoS Pro or Anti-DDoS Premium instances to associate. You can associate up to 100 instances.</p>
     */
    @NameInMap("InstanceIds")
    public java.util.List<String> instanceIds;

    /**
     * <p>The protocol information of the forwarding rules for the website service. The value is a JSON array converted to a string. Each element in the JSON array is a JSON struct that contains the following fields:</p>
     * <ul>
     * <li><strong>ProxyType</strong>: String | Required | The protocol type of the website. Valid values: <strong>http</strong>, <strong>https</strong>, <strong>websocket</strong>, and <strong>websockets</strong>.</li>
     * <li><strong>ProxyPorts</strong>: Array | Required | The port numbers corresponding to the protocol.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;ProxyType&quot;:&quot;https&quot;,&quot;ProxyPorts&quot;:[443]}]</p>
     */
    @NameInMap("ProxyTypes")
    public String proxyTypes;

    /**
     * <p>The list of origin server addresses.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("RealServers")
    public java.util.List<String> realServers;

    /**
     * <p>The ID of the resource group to which the Anti-DDoS Pro or Anti-DDoS Premium instance belongs in Resource Management. Default value: empty, which indicates the default resource group.</p>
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
     * <li><strong>0</strong>: IP address of the origin server.</li>
     * <li><strong>1</strong>: Domain name of the origin server. This value is typically used when another proxy service, such as WAF, is deployed between the origin server and the Anti-DDoS Pro or Anti-DDoS Premium instance. It specifies the redirect address of the proxy service, such as the CNAME address of WAF.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("RsType")
    public Integer rsType;

    public static ModifyWebRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyWebRuleRequest self = new ModifyWebRuleRequest();
        return TeaModel.build(map, self);
    }

    public ModifyWebRuleRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public ModifyWebRuleRequest setHttpsExt(String httpsExt) {
        this.httpsExt = httpsExt;
        return this;
    }
    public String getHttpsExt() {
        return this.httpsExt;
    }

    public ModifyWebRuleRequest setInstanceIds(java.util.List<String> instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
    }

    public ModifyWebRuleRequest setProxyTypes(String proxyTypes) {
        this.proxyTypes = proxyTypes;
        return this;
    }
    public String getProxyTypes() {
        return this.proxyTypes;
    }

    public ModifyWebRuleRequest setRealServers(java.util.List<String> realServers) {
        this.realServers = realServers;
        return this;
    }
    public java.util.List<String> getRealServers() {
        return this.realServers;
    }

    public ModifyWebRuleRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ModifyWebRuleRequest setRsType(Integer rsType) {
        this.rsType = rsType;
        return this;
    }
    public Integer getRsType() {
        return this.rsType;
    }

}
