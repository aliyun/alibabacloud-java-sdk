// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.quickbi_public20220101.models;

import com.aliyun.tea.*;

public class SetUserCreditLimitRequest extends TeaModel {
    /**
     * <p>The individual credit limit. Valid values:</p>
     * <ul>
     * <li>Not specified: No limit is set for the individual.</li>
     * <li>0: The account is locked.</li>
     * <li>Greater than 0: A specific limit that does not exceed the total quota of the organization. Negative values are invalid.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("CreditLimit")
    public Double creditLimit;

    /**
     * <p>The list of target user group IDs, separated by commas. Members of child user groups are recursively included.</p>
     * 
     * <strong>example:</strong>
     * <p>asdasa</p>
     */
    @NameInMap("UserGroupIds")
    public String userGroupIds;

    /**
     * <p>The list of target user IDs, separated by commas. You must specify at least one of UserIds and UserGroupIds. If both are specified, the union of the two is used.</p>
     * 
     * <strong>example:</strong>
     * <p>sasdasda</p>
     */
    @NameInMap("UserIds")
    public String userIds;

    public static SetUserCreditLimitRequest build(java.util.Map<String, ?> map) throws Exception {
        SetUserCreditLimitRequest self = new SetUserCreditLimitRequest();
        return TeaModel.build(map, self);
    }

    public SetUserCreditLimitRequest setCreditLimit(Double creditLimit) {
        this.creditLimit = creditLimit;
        return this;
    }
    public Double getCreditLimit() {
        return this.creditLimit;
    }

    public SetUserCreditLimitRequest setUserGroupIds(String userGroupIds) {
        this.userGroupIds = userGroupIds;
        return this;
    }
    public String getUserGroupIds() {
        return this.userGroupIds;
    }

    public SetUserCreditLimitRequest setUserIds(String userIds) {
        this.userIds = userIds;
        return this;
    }
    public String getUserIds() {
        return this.userIds;
    }

}
