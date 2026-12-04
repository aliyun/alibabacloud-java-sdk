// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eiam20211201.models;

import com.aliyun.tea.*;

public class ListIdentityProvidersRequest extends TeaModel {
    /**
     * <p>The direction of the identity provider.</p>
     * 
     * <strong>example:</strong>
     * <p>pull</p>
     */
    @NameInMap("Direction")
    public String direction;

    /**
     * <p>Filters identity providers by an exact identity provider type URN. This parameter can be used with Direction. If this parameter is omitted, all visible types are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>urn:alibaba:idaas:idp:alibaba:dingtalk:orgapp:pull</p>
     */
    @NameInMap("IdentityProviderType")
    public String identityProviderType;

    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    public static ListIdentityProvidersRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIdentityProvidersRequest self = new ListIdentityProvidersRequest();
        return TeaModel.build(map, self);
    }

    public ListIdentityProvidersRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public ListIdentityProvidersRequest setIdentityProviderType(String identityProviderType) {
        this.identityProviderType = identityProviderType;
        return this;
    }
    public String getIdentityProviderType() {
        return this.identityProviderType;
    }

    public ListIdentityProvidersRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ListIdentityProvidersRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListIdentityProvidersRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

}
