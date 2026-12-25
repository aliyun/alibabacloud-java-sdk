// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeExpressSyncSharesRequest extends TeaModel {
    /**
     * <p>A list of express synchronization group IDs. The IDs are separated by commas.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sync-0002xetjdlxne2sd***,sync-0004agfrbke1l39p***</p>
     */
    @NameInMap("ExpressSyncIds")
    public String expressSyncIds;

    /**
     * <p>Specifies whether to query the shares that have been added to the express synchronization group. Valid values:</p>
     * <ul>
     * <li>true: queries the information about shares that can be added to the express synchronization group.</li>
     * <li>false: queries the information about shares that are in the express synchronization group.</li>
     * </ul>
     * <p>Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsExternal")
    public Boolean isExternal;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static DescribeExpressSyncSharesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeExpressSyncSharesRequest self = new DescribeExpressSyncSharesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeExpressSyncSharesRequest setExpressSyncIds(String expressSyncIds) {
        this.expressSyncIds = expressSyncIds;
        return this;
    }
    public String getExpressSyncIds() {
        return this.expressSyncIds;
    }

    public DescribeExpressSyncSharesRequest setIsExternal(Boolean isExternal) {
        this.isExternal = isExternal;
        return this;
    }
    public Boolean getIsExternal() {
        return this.isExternal;
    }

    public DescribeExpressSyncSharesRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
