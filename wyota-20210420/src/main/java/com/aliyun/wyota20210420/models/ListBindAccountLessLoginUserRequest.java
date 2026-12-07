// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ListBindAccountLessLoginUserRequest extends TeaModel {
    /**
     * <p>The terminal type. Valid values: 1: Zero client. 2: Soft client.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ClientType")
    public Integer clientType;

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

    public static ListBindAccountLessLoginUserRequest build(java.util.Map<String, ?> map) throws Exception {
        ListBindAccountLessLoginUserRequest self = new ListBindAccountLessLoginUserRequest();
        return TeaModel.build(map, self);
    }

    public ListBindAccountLessLoginUserRequest setClientType(Integer clientType) {
        this.clientType = clientType;
        return this;
    }
    public Integer getClientType() {
        return this.clientType;
    }

    public ListBindAccountLessLoginUserRequest setEndUserIds(java.util.List<String> endUserIds) {
        this.endUserIds = endUserIds;
        return this;
    }
    public java.util.List<String> getEndUserIds() {
        return this.endUserIds;
    }

    public ListBindAccountLessLoginUserRequest setMainBizType(String mainBizType) {
        this.mainBizType = mainBizType;
        return this;
    }
    public String getMainBizType() {
        return this.mainBizType;
    }

}
