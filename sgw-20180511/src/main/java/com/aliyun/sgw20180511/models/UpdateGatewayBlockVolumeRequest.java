// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class UpdateGatewayBlockVolumeRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable Challenge-Handshake Authentication Protocol (CHAP) authentication for the iSCSI volume. Inbound CHAP is supported. Valid values:</p>
     * <ul>
     * <li>false (default): CHAP authentication is disabled.</li>
     * <li>true: CHAP authentication is enabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ChapEnabled")
    public Boolean chapEnabled;

    /**
     * <p>The password for inbound CHAP authentication when CHAP authentication is enabled for the iSCSI volume. The password must be 12 to 16 characters in length and can contain letters, digits, and the following special characters: !, @, #, $, %, ^, &amp;, and *.</p>
     * <blockquote>
     * <p>This parameter is invalid when CHAP authentication is disabled.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ChapInPassword</p>
     */
    @NameInMap("ChapInPassword")
    public String chapInPassword;

    /**
     * <p>The username for inbound CHAP authentication when CHAP authentication is enabled for the iSCSI volume. The username must be 1 to 32 characters in length and can contain letters and digits.</p>
     * <blockquote>
     * <p>This parameter is invalid when CHAP authentication is disabled.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>user</p>
     */
    @NameInMap("ChapInUser")
    public String chapInUser;

    /**
     * <p>The ID of the gateway.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-000eg44nmxbsfwbvq***</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The index ID. You can call the DescribeGatewayBlockVolumes operation to query the index ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>NFSalex***</p>
     */
    @NameInMap("IndexId")
    public String indexId;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The size of the block volume. Unit: GB. Valid values: 1 to 262144. Default value: 100.</p>
     * <blockquote>
     * <p>This parameter is invalid when recovery is enabled.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("Size")
    public Long size;

    public static UpdateGatewayBlockVolumeRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateGatewayBlockVolumeRequest self = new UpdateGatewayBlockVolumeRequest();
        return TeaModel.build(map, self);
    }

    public UpdateGatewayBlockVolumeRequest setChapEnabled(Boolean chapEnabled) {
        this.chapEnabled = chapEnabled;
        return this;
    }
    public Boolean getChapEnabled() {
        return this.chapEnabled;
    }

    public UpdateGatewayBlockVolumeRequest setChapInPassword(String chapInPassword) {
        this.chapInPassword = chapInPassword;
        return this;
    }
    public String getChapInPassword() {
        return this.chapInPassword;
    }

    public UpdateGatewayBlockVolumeRequest setChapInUser(String chapInUser) {
        this.chapInUser = chapInUser;
        return this;
    }
    public String getChapInUser() {
        return this.chapInUser;
    }

    public UpdateGatewayBlockVolumeRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public UpdateGatewayBlockVolumeRequest setIndexId(String indexId) {
        this.indexId = indexId;
        return this;
    }
    public String getIndexId() {
        return this.indexId;
    }

    public UpdateGatewayBlockVolumeRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public UpdateGatewayBlockVolumeRequest setSize(Long size) {
        this.size = size;
        return this;
    }
    public Long getSize() {
        return this.size;
    }

}
