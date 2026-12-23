// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class ModifyInstancesSSLShrinkRequest extends TeaModel {
    /**
     * <p>The certificate type. Only <strong>custom</strong> is supported, which indicates that a custom certificate is used.</p>
     * <blockquote>
     * <p>This parameter is required when <strong>SSLEnabled</strong> is set to <strong>1</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("CAType")
    public String CAType;

    /**
     * <p>The IDs of the AI application instances. You can specify up to 10 instance IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[
     *     &quot;ra-supabase-xxx&quot;,
     *     &quot;ra-supabase-xxx&quot;
     *   ]</p>
     */
    @NameInMap("InstanceNames")
    public String instanceNamesShrink;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>Specifies whether to enable or shutdown SSL. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Enable.</li>
     * <li><strong>0</strong>: Shutdown.<blockquote>
     * <ul>
     * <li>If the instance has a system domain name, SSL cannot be shutdown to ensure HTTPS services for the system domain name. If a custom certificate is currently in use, setting SSLEnabled to 0 triggers an automatic switchover to the system certificate (CAType changes to system, and the certificate content is no longer returned). If the system certificate is already in use, it remains unchanged. SSL is shutdown only when SSLEnabled is set to 0 for instances without a system domain name.</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SSLEnabled")
    public Integer SSLEnabled;

    /**
     * <p>The content of the custom certificate.</p>
     * <blockquote>
     * <p>This parameter is required when <strong>CAType</strong> is set to <strong>custom</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN CERTIFICATE-----MIID*****QqEP-----END CERTIFICATE-----</p>
     */
    @NameInMap("ServerCert")
    public String serverCert;

    /**
     * <p>The private key of the certificate.</p>
     * <blockquote>
     * <p>This parameter is required when <strong>CAType</strong> is set to <strong>custom</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN PRIVATE KEY-----MIIE****ihfg==-----END PRIVATE KEY-----</p>
     */
    @NameInMap("ServerKey")
    public String serverKey;

    public static ModifyInstancesSSLShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyInstancesSSLShrinkRequest self = new ModifyInstancesSSLShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ModifyInstancesSSLShrinkRequest setCAType(String CAType) {
        this.CAType = CAType;
        return this;
    }
    public String getCAType() {
        return this.CAType;
    }

    public ModifyInstancesSSLShrinkRequest setInstanceNamesShrink(String instanceNamesShrink) {
        this.instanceNamesShrink = instanceNamesShrink;
        return this;
    }
    public String getInstanceNamesShrink() {
        return this.instanceNamesShrink;
    }

    public ModifyInstancesSSLShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ModifyInstancesSSLShrinkRequest setSSLEnabled(Integer SSLEnabled) {
        this.SSLEnabled = SSLEnabled;
        return this;
    }
    public Integer getSSLEnabled() {
        return this.SSLEnabled;
    }

    public ModifyInstancesSSLShrinkRequest setServerCert(String serverCert) {
        this.serverCert = serverCert;
        return this;
    }
    public String getServerCert() {
        return this.serverCert;
    }

    public ModifyInstancesSSLShrinkRequest setServerKey(String serverKey) {
        this.serverKey = serverKey;
        return this;
    }
    public String getServerKey() {
        return this.serverKey;
    }

}
