// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ListAuthorizedInstancesForUserRequest extends TeaModel {
    /**
     * <p>The database type. Valid values:</p>
     * <ul>
     * <li><strong>MySQL</strong></li>
     * <li><strong>SQLServer</strong></li>
     * <li><strong>PostgreSQL</strong></li>
     * <li><strong>Oracle</strong></li>
     * <li><strong>DRDS</strong></li>
     * <li><strong>OceanBase</strong></li>
     * <li><strong>Mongo</strong></li>
     * <li><strong>Redis</strong></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>MySQL</p>
     */
    @NameInMap("DbType")
    public String dbType;

    /**
     * <p>The environment type. Valid values:</p>
     * <ul>
     * <li><strong>product</strong>: Production environment.</li>
     * <li><strong>dev</strong>: Development environment.</li>
     * <li><strong>pre</strong>: Staging environment.</li>
     * <li><strong>test</strong>: Test environment.</li>
     * <li><strong>sit</strong>: SIT environment.</li>
     * <li><strong>uat</strong>: UAT environment.</li>
     * <li><strong>pet</strong>: Stress testing environment.</li>
     * <li><strong>stag</strong>: STAG environment.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>product</p>
     */
    @NameInMap("EnvType")
    public String envType;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public String pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public String pageSize;

    /**
     * <p>The search keyword.</p>
     * 
     * <strong>example:</strong>
     * <p>policy_test</p>
     */
    @NameInMap("SearchKey")
    public String searchKey;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can obtain the tenant ID by moving the pointer over the profile picture in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    /**
     * <p>The user ID. You can call the <a href="https://help.aliyun.com/document_detail/465816.html">GetUser</a> operation to obtain the value of this parameter.</p>
     * <blockquote>
     * <p>Required when the IdentityType parameter is set to USER.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>51****</p>
     */
    @NameInMap("UserId")
    public String userId;

    public static ListAuthorizedInstancesForUserRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAuthorizedInstancesForUserRequest self = new ListAuthorizedInstancesForUserRequest();
        return TeaModel.build(map, self);
    }

    public ListAuthorizedInstancesForUserRequest setDbType(String dbType) {
        this.dbType = dbType;
        return this;
    }
    public String getDbType() {
        return this.dbType;
    }

    public ListAuthorizedInstancesForUserRequest setEnvType(String envType) {
        this.envType = envType;
        return this;
    }
    public String getEnvType() {
        return this.envType;
    }

    public ListAuthorizedInstancesForUserRequest setPageNumber(String pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public String getPageNumber() {
        return this.pageNumber;
    }

    public ListAuthorizedInstancesForUserRequest setPageSize(String pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public String getPageSize() {
        return this.pageSize;
    }

    public ListAuthorizedInstancesForUserRequest setSearchKey(String searchKey) {
        this.searchKey = searchKey;
        return this;
    }
    public String getSearchKey() {
        return this.searchKey;
    }

    public ListAuthorizedInstancesForUserRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

    public ListAuthorizedInstancesForUserRequest setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

}
