// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eventbridge20200401.models;

import com.aliyun.tea.*;

public class SinkHttpsParameters extends TeaModel {
    /**
     * <p>HTTP Body</p>
     */
    @NameInMap("Body")
    public SinkHttpsParametersBody body;

    /**
     * <p>The HTTP method.</p>
     * 
     * <strong>example:</strong>
     * <p>POST</p>
     */
    @NameInMap("Method")
    public String method;

    /**
     * <p>The network type. Valid values: PrivateNetwork and PublicNetwork.</p>
     * 
     * <strong>example:</strong>
     * <p>PublicNetwork</p>
     */
    @NameInMap("NetworkType")
    public String networkType;

    /**
     * <p>The security group.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-a1b2c3d4e5f6g7h8i9j0</p>
     */
    @NameInMap("SecurityGroupId")
    public String securityGroupId;

    /**
     * <p>The ID of the CA trust certificate. This parameter is required when TLS is enabled. The ID refers to the CA certificate uploaded in Certificate Management Service (CAS). It is used to verify the validity of the HTTPS server certificate and prevent man-in-the-middle attacks.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Value&quot;:&quot;1234567-cn-hangzhou&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
     */
    @NameInMap("TlsCaCertId")
    public SinkHttpsParametersTlsCaCertId tlsCaCertId;

    /**
     * <p>The ID of the client certificate. This parameter is required for mutual TLS (mTLS) authentication. The ID refers to the client certificate uploaded in CAS. After this parameter is configured, mTLS authentication is enabled, and the HTTPS server verifies the identity of the client.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Value&quot;:&quot;7654321-cn-hangzhou&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
     */
    @NameInMap("TlsClientCertId")
    public SinkHttpsParametersTlsClientCertId tlsClientCertId;

    /**
     * <p>Specifies whether to enable custom TLS configuration. Valid values:</p>
     * <ul>
     * <li>true: Enabled.</li>
     * <li>false: Disabled.
     * If enabled, you can configure one-way or mutual TLS (mTLS) authentication by using TlsCaCertId and TlsClientCertId.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Value&quot;:&quot;true&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
     */
    @NameInMap("TlsEnabled")
    public SinkHttpsParametersTlsEnabled tlsEnabled;

    /**
     * <p>The allowed TLS TLS versions. Separate multiple versions with commas (,). If this parameter is not specified, the default TLS versions of the server are used.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Value&quot;:&quot;TLSv1.2,TLSv1.3&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
     */
    @NameInMap("TlsProtocols")
    public SinkHttpsParametersTlsProtocols tlsProtocols;

    /**
     * <p>The name of the RAM role. This role provides authorization for the event bus EventBridge to read the certificate content in CAS. You must create the role in the Resource Access Management (RAM) console and update the Settings to set the trusted service to the event bus.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Value&quot;:&quot;AliyunEventBridgeAccessingCASRole&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
     */
    @NameInMap("TlsRoleName")
    public SinkHttpsParametersTlsRoleName tlsRoleName;

    /**
     * <p>Specifies whether to verify the hostname in the server certificate. Valid values:</p>
     * <ul>
     * <li>true: Verified.</li>
     * <li>false: Not verified.
     * Default value: true.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Value&quot;:&quot;true&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
     */
    @NameInMap("TlsVerifyHostname")
    public SinkHttpsParametersTlsVerifyHostname tlsVerifyHostname;

    /**
     * <p>HTTP Token</p>
     * 
     * <strong>example:</strong>
     * <p>token-****</p>
     */
    @NameInMap("Token")
    public String token;

    /**
     * <p>The HTTP/HTTPS URL.</p>
     */
    @NameInMap("URL")
    public SinkHttpsParametersURL URL;

    /**
     * <p>The vSwitch IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-a1b2c3d4e5f6g7h8i9j0k</p>
     */
    @NameInMap("VSwitchIds")
    public String vSwitchIds;

    /**
     * <p>vpc ID</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-a1b2c3d4e5f6g7h8i9j0k</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    public static SinkHttpsParameters build(java.util.Map<String, ?> map) throws Exception {
        SinkHttpsParameters self = new SinkHttpsParameters();
        return TeaModel.build(map, self);
    }

    public SinkHttpsParameters setBody(SinkHttpsParametersBody body) {
        this.body = body;
        return this;
    }
    public SinkHttpsParametersBody getBody() {
        return this.body;
    }

    public SinkHttpsParameters setMethod(String method) {
        this.method = method;
        return this;
    }
    public String getMethod() {
        return this.method;
    }

    public SinkHttpsParameters setNetworkType(String networkType) {
        this.networkType = networkType;
        return this;
    }
    public String getNetworkType() {
        return this.networkType;
    }

    public SinkHttpsParameters setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
        return this;
    }
    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    public SinkHttpsParameters setTlsCaCertId(SinkHttpsParametersTlsCaCertId tlsCaCertId) {
        this.tlsCaCertId = tlsCaCertId;
        return this;
    }
    public SinkHttpsParametersTlsCaCertId getTlsCaCertId() {
        return this.tlsCaCertId;
    }

    public SinkHttpsParameters setTlsClientCertId(SinkHttpsParametersTlsClientCertId tlsClientCertId) {
        this.tlsClientCertId = tlsClientCertId;
        return this;
    }
    public SinkHttpsParametersTlsClientCertId getTlsClientCertId() {
        return this.tlsClientCertId;
    }

    public SinkHttpsParameters setTlsEnabled(SinkHttpsParametersTlsEnabled tlsEnabled) {
        this.tlsEnabled = tlsEnabled;
        return this;
    }
    public SinkHttpsParametersTlsEnabled getTlsEnabled() {
        return this.tlsEnabled;
    }

    public SinkHttpsParameters setTlsProtocols(SinkHttpsParametersTlsProtocols tlsProtocols) {
        this.tlsProtocols = tlsProtocols;
        return this;
    }
    public SinkHttpsParametersTlsProtocols getTlsProtocols() {
        return this.tlsProtocols;
    }

    public SinkHttpsParameters setTlsRoleName(SinkHttpsParametersTlsRoleName tlsRoleName) {
        this.tlsRoleName = tlsRoleName;
        return this;
    }
    public SinkHttpsParametersTlsRoleName getTlsRoleName() {
        return this.tlsRoleName;
    }

    public SinkHttpsParameters setTlsVerifyHostname(SinkHttpsParametersTlsVerifyHostname tlsVerifyHostname) {
        this.tlsVerifyHostname = tlsVerifyHostname;
        return this;
    }
    public SinkHttpsParametersTlsVerifyHostname getTlsVerifyHostname() {
        return this.tlsVerifyHostname;
    }

    public SinkHttpsParameters setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

    public SinkHttpsParameters setURL(SinkHttpsParametersURL URL) {
        this.URL = URL;
        return this;
    }
    public SinkHttpsParametersURL getURL() {
        return this.URL;
    }

    public SinkHttpsParameters setVSwitchIds(String vSwitchIds) {
        this.vSwitchIds = vSwitchIds;
        return this;
    }
    public String getVSwitchIds() {
        return this.vSwitchIds;
    }

    public SinkHttpsParameters setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public static class SinkHttpsParametersBody extends TeaModel {
        /**
         * <p>Form</p>
         * 
         * <strong>example:</strong>
         * <p>TEMPLATE</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>Template</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;message&quot;:&quot;${message}&quot;}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>Value</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;message&quot;:&quot;$.data.message&quot;}</p>
         */
        @NameInMap("Value")
        public String value;

        public static SinkHttpsParametersBody build(java.util.Map<String, ?> map) throws Exception {
            SinkHttpsParametersBody self = new SinkHttpsParametersBody();
            return TeaModel.build(map, self);
        }

        public SinkHttpsParametersBody setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public SinkHttpsParametersBody setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public SinkHttpsParametersBody setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class SinkHttpsParametersTlsCaCertId extends TeaModel {
        /**
         * <p>The method used to generate the parameter value. Valid values:</p>
         * <ul>
         * <li>CONSTANT: Constant.</li>
         * <li>JSONPATH: Extracted from the event content.</li>
         * <li>TEMPLATE: Template.
         * Default value: CONSTANT.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template content. This parameter is required when Form is set to TEMPLATE.</p>
         * 
         * <strong>example:</strong>
         * <p>${tlsCaCertId}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The parameter value. Specify the ID of the CA certificate in CAS.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567-cn-hangzhou</p>
         */
        @NameInMap("Value")
        public String value;

        public static SinkHttpsParametersTlsCaCertId build(java.util.Map<String, ?> map) throws Exception {
            SinkHttpsParametersTlsCaCertId self = new SinkHttpsParametersTlsCaCertId();
            return TeaModel.build(map, self);
        }

        public SinkHttpsParametersTlsCaCertId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public SinkHttpsParametersTlsCaCertId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public SinkHttpsParametersTlsCaCertId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class SinkHttpsParametersTlsClientCertId extends TeaModel {
        /**
         * <p>The method used to generate the parameter value. Valid values:</p>
         * <ul>
         * <li>CONSTANT: Constant.</li>
         * <li>JSONPATH: Extracted from the event content.</li>
         * <li>TEMPLATE: Template.
         * Default value: CONSTANT.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template content. This parameter is required when Form is set to TEMPLATE.</p>
         * 
         * <strong>example:</strong>
         * <p>${tlsClientCertId}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The parameter value. Specify the ID of the client certificate in CAS.</p>
         * 
         * <strong>example:</strong>
         * <p>7654321-cn-hangzhou</p>
         */
        @NameInMap("Value")
        public String value;

        public static SinkHttpsParametersTlsClientCertId build(java.util.Map<String, ?> map) throws Exception {
            SinkHttpsParametersTlsClientCertId self = new SinkHttpsParametersTlsClientCertId();
            return TeaModel.build(map, self);
        }

        public SinkHttpsParametersTlsClientCertId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public SinkHttpsParametersTlsClientCertId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public SinkHttpsParametersTlsClientCertId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class SinkHttpsParametersTlsEnabled extends TeaModel {
        /**
         * <p>The method used to generate the parameter value. Valid values:</p>
         * <ul>
         * <li>CONSTANT: Constant.</li>
         * <li>JSONPATH: Extracted from the event content.</li>
         * <li>TEMPLATE: Template.
         * Default value: CONSTANT.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template content. This parameter is required when Form is set to TEMPLATE.</p>
         * 
         * <strong>example:</strong>
         * <p>${tlsEnabled}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The parameter value. Specify whether to enable TLS. Valid values: true and false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Value")
        public String value;

        public static SinkHttpsParametersTlsEnabled build(java.util.Map<String, ?> map) throws Exception {
            SinkHttpsParametersTlsEnabled self = new SinkHttpsParametersTlsEnabled();
            return TeaModel.build(map, self);
        }

        public SinkHttpsParametersTlsEnabled setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public SinkHttpsParametersTlsEnabled setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public SinkHttpsParametersTlsEnabled setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class SinkHttpsParametersTlsProtocols extends TeaModel {
        /**
         * <p>The method used to generate the parameter value. Valid values:</p>
         * <ul>
         * <li>CONSTANT: Constant.</li>
         * <li>JSONPATH: Extracted from the event content.</li>
         * <li>TEMPLATE: Template.
         * Default value: CONSTANT.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template content. This parameter is required when Form is set to TEMPLATE.</p>
         * 
         * <strong>example:</strong>
         * <p>${tlsProtocols}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The parameter value. Specify the allowed TLS protocol versions. Separate multiple versions with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>TLSv1.2,TLSv1.3</p>
         */
        @NameInMap("Value")
        public String value;

        public static SinkHttpsParametersTlsProtocols build(java.util.Map<String, ?> map) throws Exception {
            SinkHttpsParametersTlsProtocols self = new SinkHttpsParametersTlsProtocols();
            return TeaModel.build(map, self);
        }

        public SinkHttpsParametersTlsProtocols setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public SinkHttpsParametersTlsProtocols setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public SinkHttpsParametersTlsProtocols setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class SinkHttpsParametersTlsRoleName extends TeaModel {
        /**
         * <p>The method used to generate the parameter value. Valid values:</p>
         * <ul>
         * <li>CONSTANT: Constant.</li>
         * <li>JSONPATH: Extracted from the event content.</li>
         * <li>TEMPLATE: Template.
         * Default value: CONSTANT.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template content. This parameter is required when Form is set to TEMPLATE.</p>
         * 
         * <strong>example:</strong>
         * <p>${tlsRoleName}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The parameter value. Specify the name of the RAM role.</p>
         * 
         * <strong>example:</strong>
         * <p>AliyunEventBridgeAccessingCASRole</p>
         */
        @NameInMap("Value")
        public String value;

        public static SinkHttpsParametersTlsRoleName build(java.util.Map<String, ?> map) throws Exception {
            SinkHttpsParametersTlsRoleName self = new SinkHttpsParametersTlsRoleName();
            return TeaModel.build(map, self);
        }

        public SinkHttpsParametersTlsRoleName setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public SinkHttpsParametersTlsRoleName setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public SinkHttpsParametersTlsRoleName setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class SinkHttpsParametersTlsVerifyHostname extends TeaModel {
        /**
         * <p>The method used to generate the parameter value. Valid values:</p>
         * <ul>
         * <li>CONSTANT: Constant.</li>
         * <li>JSONPATH: Extracted from the event content.</li>
         * <li>TEMPLATE: Template.
         * Default value: CONSTANT.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template content. This parameter is required when Form is set to TEMPLATE.</p>
         * 
         * <strong>example:</strong>
         * <p>${tlsVerifyHostname}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The parameter value. Specify whether to verify the hostname in the server certificate. Valid values: true and false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Value")
        public String value;

        public static SinkHttpsParametersTlsVerifyHostname build(java.util.Map<String, ?> map) throws Exception {
            SinkHttpsParametersTlsVerifyHostname self = new SinkHttpsParametersTlsVerifyHostname();
            return TeaModel.build(map, self);
        }

        public SinkHttpsParametersTlsVerifyHostname setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public SinkHttpsParametersTlsVerifyHostname setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public SinkHttpsParametersTlsVerifyHostname setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class SinkHttpsParametersURL extends TeaModel {
        /**
         * <p>Form</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>Template</p>
         * 
         * <strong>example:</strong>
         * <p>https://${host}/events</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>Value</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/events">https://example.com/events</a></p>
         */
        @NameInMap("Value")
        public String value;

        public static SinkHttpsParametersURL build(java.util.Map<String, ?> map) throws Exception {
            SinkHttpsParametersURL self = new SinkHttpsParametersURL();
            return TeaModel.build(map, self);
        }

        public SinkHttpsParametersURL setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public SinkHttpsParametersURL setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public SinkHttpsParametersURL setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
