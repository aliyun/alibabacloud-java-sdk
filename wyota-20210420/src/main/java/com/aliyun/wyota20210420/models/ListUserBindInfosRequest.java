// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ListUserBindInfosRequest extends TeaModel {
    /**
     * <p>The Active Directory (AD) domain.</p>
     * 
     * <strong>example:</strong>
     * <p>ad.example.com</p>
     */
    @NameInMap("AdDomain")
    public String adDomain;

    /**
     * <p>The client type. Valid values:</p>
     * <ul>
     * <li>1: Zero client.</li>
     * <li>2: Software client.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ClientType")
    public Integer clientType;

    /**
     * <p>directoryId</p>
     * 
     * <strong>example:</strong>
     * <p>d-83k2example</p>
     */
    @NameInMap("DirectoryId")
    public String directoryId;

    /**
     * <p>The list of user logon identifiers.</p>
     */
    @NameInMap("EndUserIds")
    public java.util.List<String> endUserIds;

    /**
     * <p>The main business type.</p>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("MainBizType")
    public String mainBizType;

    /**
     * <p>The user type. Valid values: SIMPLE and AD.</p>
     * 
     * <strong>example:</strong>
     * <p>SIMPLE</p>
     */
    @NameInMap("UserType")
    public String userType;

    public static ListUserBindInfosRequest build(java.util.Map<String, ?> map) throws Exception {
        ListUserBindInfosRequest self = new ListUserBindInfosRequest();
        return TeaModel.build(map, self);
    }

    public ListUserBindInfosRequest setAdDomain(String adDomain) {
        this.adDomain = adDomain;
        return this;
    }
    public String getAdDomain() {
        return this.adDomain;
    }

    public ListUserBindInfosRequest setClientType(Integer clientType) {
        this.clientType = clientType;
        return this;
    }
    public Integer getClientType() {
        return this.clientType;
    }

    public ListUserBindInfosRequest setDirectoryId(String directoryId) {
        this.directoryId = directoryId;
        return this;
    }
    public String getDirectoryId() {
        return this.directoryId;
    }

    public ListUserBindInfosRequest setEndUserIds(java.util.List<String> endUserIds) {
        this.endUserIds = endUserIds;
        return this;
    }
    public java.util.List<String> getEndUserIds() {
        return this.endUserIds;
    }

    public ListUserBindInfosRequest setMainBizType(String mainBizType) {
        this.mainBizType = mainBizType;
        return this;
    }
    public String getMainBizType() {
        return this.mainBizType;
    }

    public ListUserBindInfosRequest setUserType(String userType) {
        this.userType = userType;
        return this;
    }
    public String getUserType() {
        return this.userType;
    }

}
