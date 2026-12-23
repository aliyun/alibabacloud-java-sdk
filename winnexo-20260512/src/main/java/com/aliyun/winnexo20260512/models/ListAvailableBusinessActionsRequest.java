// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListAvailableBusinessActionsRequest extends TeaModel {
    /**
     * <p>The access token of the application to call.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The list of digital employee references used to match business actions. Joint matching with multiple digital employees is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;sales_assistant&quot;]</p>
     */
    @NameInMap("employeeRefs")
    public java.util.List<String> employeeRefs;

    /**
     * <p>The user identifier code of the user on whose behalf the request is made.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The user ID of the user on whose behalf the request is made.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The page number for the query. Valid values: 1 to 2147483647. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("page")
    public Long page;

    /**
     * <p>The number of business actions to return per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The search keyword for business actions.</p>
     * 
     * <strong>example:</strong>
     * <p>Follow up</p>
     */
    @NameInMap("search")
    public String search;

    /**
     * <p>The ID of the tenant to which the request belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static ListAvailableBusinessActionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAvailableBusinessActionsRequest self = new ListAvailableBusinessActionsRequest();
        return TeaModel.build(map, self);
    }

    public ListAvailableBusinessActionsRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public ListAvailableBusinessActionsRequest setEmployeeRefs(java.util.List<String> employeeRefs) {
        this.employeeRefs = employeeRefs;
        return this;
    }
    public java.util.List<String> getEmployeeRefs() {
        return this.employeeRefs;
    }

    public ListAvailableBusinessActionsRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public ListAvailableBusinessActionsRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public ListAvailableBusinessActionsRequest setPage(Long page) {
        this.page = page;
        return this;
    }
    public Long getPage() {
        return this.page;
    }

    public ListAvailableBusinessActionsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListAvailableBusinessActionsRequest setSearch(String search) {
        this.search = search;
        return this;
    }
    public String getSearch() {
        return this.search;
    }

    public ListAvailableBusinessActionsRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
