// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.privatelink20200415.models;

import com.aliyun.tea.*;

public class AddUserToVpcEndpointServiceRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the value, but you must make sure that it is unique among different requests. <strong>ClientToken</strong> can contain only ASCII characters.</p>
     * 
     * <strong>example:</strong>
     * <p>0c593ea1-3bea-11e9-b96b-88e9fe637760</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to perform a dry run on the request. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: performs a dry run and does not add the account to the service whitelist. The system checks whether the required parameters are specified, the request format is valid, and the service limits are met. If the request fails the check, the corresponding error is returned. If the request passes the check, the <code>DryRunOperation</code> error code is returned.</li>
     * <li><strong>false</strong> (default): sends a regular request. If the request passes the check, an HTTP 2xx status code is returned and the operation is performed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The ID of the region where you want to add an account to the service whitelist. You can call the <a href="https://help.aliyun.com/document_detail/120468.html">DescribeRegions</a> operation to query region IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>eu-west-1</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the endpoint service.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>epsrv-hp3vpx8yqxblby3i****</p>
     */
    @NameInMap("ServiceId")
    public String serviceId;

    /**
     * <p>The service whitelist in ARN format. Valid values:</p>
     * <ul>
     * <li><code>*</code>: grants permissions to all Alibaba Cloud accounts.</li>
     * <li><code>acs:ram:*:&lt;Alibaba Cloud account UID&gt;:*</code> (the Alibaba Cloud account UID is the UID of the Alibaba Cloud account): grants permissions to a specified Alibaba Cloud account, including all RAM users, groups, and roles under the account. Currently, only authorization at the Alibaba Cloud account granularity is supported, and granular access control for RAM users, groups, or roles is not supported.</li>
     * </ul>
     * <p>Specify either UserARN or UserId. We recommend that you use UserARN.</p>
     * <blockquote>
     * <p>Notice: If the input for UserARN is an Alibaba Cloud account UID, the system will automatically transform it to the ARN format. For example, if you enter 1234567890, the system will automatically transform it to <code>acs:ram:*:1234567890:*</code>.</p>
     * </blockquote>
     * <blockquote>
     * <p>Notice: If you specify the Settings for both UserId and UserARN, their semantics must be consistent. For example, if the UserId Settings is 1234567890 and you also specify the UserARN Settings, the UserARN Settings must be <code>acs:ram:*:1234567890:*</code> or 1234567890.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>acs:ram:<em>:1234567890:</em></p>
     */
    @NameInMap("UserARN")
    public String userARN;

    /**
     * <p>The service whitelist in UID format. Enter the UID of the Alibaba Cloud account.</p>
     * <p>Specify either UserARN or UserId. We recommend that you use UserARN.</p>
     * <blockquote>
     * <p>Notice: If both UserId and UserARN are specified, they must be semantically consistent. For example, if UserId is set to 1234567890 and UserARN is also specified, UserARN must be <code>acs:ram:*:1234567890:*</code> or 1234567890.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("UserId")
    public Long userId;

    public static AddUserToVpcEndpointServiceRequest build(java.util.Map<String, ?> map) throws Exception {
        AddUserToVpcEndpointServiceRequest self = new AddUserToVpcEndpointServiceRequest();
        return TeaModel.build(map, self);
    }

    public AddUserToVpcEndpointServiceRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public AddUserToVpcEndpointServiceRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public AddUserToVpcEndpointServiceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public AddUserToVpcEndpointServiceRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }
    public String getServiceId() {
        return this.serviceId;
    }

    public AddUserToVpcEndpointServiceRequest setUserARN(String userARN) {
        this.userARN = userARN;
        return this;
    }
    public String getUserARN() {
        return this.userARN;
    }

    public AddUserToVpcEndpointServiceRequest setUserId(Long userId) {
        this.userId = userId;
        return this;
    }
    public Long getUserId() {
        return this.userId;
    }

}
