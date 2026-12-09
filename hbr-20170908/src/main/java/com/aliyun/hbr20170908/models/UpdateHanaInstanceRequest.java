// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class UpdateHanaInstanceRequest extends TeaModel {
    /**
     * <p>The alert settings. Set the value to INHERITED to use the same alert method as the backup vault.</p>
     * 
     * <strong>example:</strong>
     * <p>INHERITED</p>
     */
    @NameInMap("AlertSetting")
    public String alertSetting;

    /**
     * <p>The SAP HANA instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cl-000axjt******c6j8</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The name of the SAP HANA instance.</p>
     * 
     * <strong>example:</strong>
     * <p>SAP-HANA-DEV</p>
     */
    @NameInMap("HanaName")
    public String hanaName;

    /**
     * <p>The private or internal IP address of the primary node of the SAP HANA instance.</p>
     * 
     * <strong>example:</strong>
     * <p>47.100.XX.XX</p>
     */
    @NameInMap("Host")
    public String host;

    /**
     * <p>The instance number specified when SAP HANA is installed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>00</p>
     */
    @NameInMap("InstanceNumber")
    public Integer instanceNumber;

    /**
     * <p>The password used to connect to the SAP HANA instance.</p>
     * 
     * <strong>example:</strong>
     * <hr>
     */
    @NameInMap("Password")
    public String password;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-aekzvx7d3c4kpny</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>Specifies whether to enable SSL connections. Valid values:</p>
     * <ul>
     * <li>true: Enables SSL connections and uses SSL to connect to the database.</li>
     * <li>false: Disables SSL connections and uses a standard connection to the database.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("UseSsl")
    public Boolean useSsl;

    /**
     * <p>The username of the SYSTEMDB database.</p>
     * 
     * <strong>example:</strong>
     * <p>admin</p>
     */
    @NameInMap("UserName")
    public String userName;

    /**
     * <p>Specifies whether to verify the SSL certificate of the database server. Valid values:</p>
     * <ul>
     * <li>true: Verifies the certificate.</li>
     * <li>false: Does not verify the certificate.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ValidateCertificate")
    public Boolean validateCertificate;

    /**
     * <p>The ID of the backup vault.</p>
     * 
     * <strong>example:</strong>
     * <p>v-0003v4ah******9xp</p>
     */
    @NameInMap("VaultId")
    public String vaultId;

    public static UpdateHanaInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateHanaInstanceRequest self = new UpdateHanaInstanceRequest();
        return TeaModel.build(map, self);
    }

    public UpdateHanaInstanceRequest setAlertSetting(String alertSetting) {
        this.alertSetting = alertSetting;
        return this;
    }
    public String getAlertSetting() {
        return this.alertSetting;
    }

    public UpdateHanaInstanceRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public UpdateHanaInstanceRequest setHanaName(String hanaName) {
        this.hanaName = hanaName;
        return this;
    }
    public String getHanaName() {
        return this.hanaName;
    }

    public UpdateHanaInstanceRequest setHost(String host) {
        this.host = host;
        return this;
    }
    public String getHost() {
        return this.host;
    }

    public UpdateHanaInstanceRequest setInstanceNumber(Integer instanceNumber) {
        this.instanceNumber = instanceNumber;
        return this;
    }
    public Integer getInstanceNumber() {
        return this.instanceNumber;
    }

    public UpdateHanaInstanceRequest setPassword(String password) {
        this.password = password;
        return this;
    }
    public String getPassword() {
        return this.password;
    }

    public UpdateHanaInstanceRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public UpdateHanaInstanceRequest setUseSsl(Boolean useSsl) {
        this.useSsl = useSsl;
        return this;
    }
    public Boolean getUseSsl() {
        return this.useSsl;
    }

    public UpdateHanaInstanceRequest setUserName(String userName) {
        this.userName = userName;
        return this;
    }
    public String getUserName() {
        return this.userName;
    }

    public UpdateHanaInstanceRequest setValidateCertificate(Boolean validateCertificate) {
        this.validateCertificate = validateCertificate;
        return this;
    }
    public Boolean getValidateCertificate() {
        return this.validateCertificate;
    }

    public UpdateHanaInstanceRequest setVaultId(String vaultId) {
        this.vaultId = vaultId;
        return this;
    }
    public String getVaultId() {
        return this.vaultId;
    }

}
