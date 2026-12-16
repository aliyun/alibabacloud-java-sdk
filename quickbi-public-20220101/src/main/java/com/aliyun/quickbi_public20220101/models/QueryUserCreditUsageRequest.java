// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.quickbi_public20220101.models;

import com.aliyun.tea.*;

public class QueryUserCreditUsageRequest extends TeaModel {
    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNum")
    public Integer pageNum;

    /**
     * <p>The number of entries to return on each page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The list of user group IDs to query, separated by commas. Members of child user groups are recursively included.</p>
     * 
     * <strong>example:</strong>
     * <p>dasdaf</p>
     */
    @NameInMap("UserGroupIds")
    public String userGroupIds;

    /**
     * <p>The list of user IDs to query, separated by commas. If both UserIds and UserGroupIds are specified, the union of the two is used. If neither is specified, all active members in the organization are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>sdasda</p>
     */
    @NameInMap("UserIds")
    public String userIds;

    public static QueryUserCreditUsageRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryUserCreditUsageRequest self = new QueryUserCreditUsageRequest();
        return TeaModel.build(map, self);
    }

    public QueryUserCreditUsageRequest setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
        return this;
    }
    public Integer getPageNum() {
        return this.pageNum;
    }

    public QueryUserCreditUsageRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public QueryUserCreditUsageRequest setUserGroupIds(String userGroupIds) {
        this.userGroupIds = userGroupIds;
        return this;
    }
    public String getUserGroupIds() {
        return this.userGroupIds;
    }

    public QueryUserCreditUsageRequest setUserIds(String userIds) {
        this.userIds = userIds;
        return this;
    }
    public String getUserIds() {
        return this.userIds;
    }

}
