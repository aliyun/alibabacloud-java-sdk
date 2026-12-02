// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeServersRequest extends TeaModel {
    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The IDs of the protected servers.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;[&quot;sr-0005qxusucbi38lqfc2q&quot;,&quot;sr-0005qxusucbi38lqfc2r&quot;]&quot;</p>
     */
    @NameInMap("ServerIds")
    public String serverIds;

    /**
     * <p>The site pair ID.</p>
     * 
     * <strong>example:</strong>
     * <p>s-0007rvzart0u501t4e5r</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    public static DescribeServersRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeServersRequest self = new DescribeServersRequest();
        return TeaModel.build(map, self);
    }

    public DescribeServersRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeServersRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeServersRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public DescribeServersRequest setServerIds(String serverIds) {
        this.serverIds = serverIds;
        return this;
    }
    public String getServerIds() {
        return this.serverIds;
    }

    public DescribeServersRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

}
