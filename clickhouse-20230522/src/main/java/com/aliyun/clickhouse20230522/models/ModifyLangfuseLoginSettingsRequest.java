// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.clickhouse20230522.models;

import com.aliyun.tea.*;

public class ModifyLangfuseLoginSettingsRequest extends TeaModel {
    /**
     * <p>The Langfuse instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>lfs-bp1*****</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>Specifies whether to disable registration through the Langfuse UI. Valid values:</p>
     * <ul>
     * <li>true: Registration is disabled.</li>
     * <li>false: Registration is allowed.</li>
     * </ul>
     * <p>This parameter is required.</p>
     */
    @NameInMap("DisableSignup")
    public Boolean disableSignup;

    /**
     * <p>Specifies whether to disable username and password logon. Valid values:</p>
     * <ul>
     * <li>true: Username and password logon is disabled.</li>
     * <li>false: Username and password logon is allowed.
     * If username and password logon is disabled, users can log on only through SSO.</li>
     * </ul>
     * <p>This parameter is required.</p>
     */
    @NameInMap("DisableUsernamePassword")
    public Boolean disableUsernamePassword;

    /**
     * <p>The type of the logon endpoint. This parameter determines whether the SSO callback base URL uses a public endpoint or a VPC internal endpoint. Valid values:</p>
     * <ul>
     * <li>public: public network.</li>
     * <li>vpc: VPC internal network.
     * The value is case-insensitive.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>public</p>
     */
    @NameInMap("LoginEndpointType")
    public String loginEndpointType;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ModifyLangfuseLoginSettingsRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyLangfuseLoginSettingsRequest self = new ModifyLangfuseLoginSettingsRequest();
        return TeaModel.build(map, self);
    }

    public ModifyLangfuseLoginSettingsRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public ModifyLangfuseLoginSettingsRequest setDisableSignup(Boolean disableSignup) {
        this.disableSignup = disableSignup;
        return this;
    }
    public Boolean getDisableSignup() {
        return this.disableSignup;
    }

    public ModifyLangfuseLoginSettingsRequest setDisableUsernamePassword(Boolean disableUsernamePassword) {
        this.disableUsernamePassword = disableUsernamePassword;
        return this;
    }
    public Boolean getDisableUsernamePassword() {
        return this.disableUsernamePassword;
    }

    public ModifyLangfuseLoginSettingsRequest setLoginEndpointType(String loginEndpointType) {
        this.loginEndpointType = loginEndpointType;
        return this;
    }
    public String getLoginEndpointType() {
        return this.loginEndpointType;
    }

    public ModifyLangfuseLoginSettingsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
