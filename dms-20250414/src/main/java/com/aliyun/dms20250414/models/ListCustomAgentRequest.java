// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms20250414.models;

import com.aliyun.tea.*;

public class ListCustomAgentRequest extends TeaModel {
    /**
     * <p>The custom agent type.</p>
     * <ul>
     * <li>Default: System built-in custom agent.</li>
     * <li>Common: Regular custom agent.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Common</p>
     */
    @NameInMap("AgentType")
    public String agentType;

    /**
     * <p>The page number. Pages start from page 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Specifies whether to query all custom agents in the released state. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("QueryAllReleased")
    public Boolean queryAllReleased;

    /**
     * <p>The search keyword. Supports fuzzy search by custom agent name and description.</p>
     * 
     * <strong>example:</strong>
     * <p>Test agent</p>
     */
    @NameInMap("SearchKey")
    public String searchKey;

    /**
     * <p>The status of the custom agent.</p>
     * 
     * <strong>example:</strong>
     * <p>RELEASED</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>56kv1pvl9uvt9**********bb</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static ListCustomAgentRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCustomAgentRequest self = new ListCustomAgentRequest();
        return TeaModel.build(map, self);
    }

    public ListCustomAgentRequest setAgentType(String agentType) {
        this.agentType = agentType;
        return this;
    }
    public String getAgentType() {
        return this.agentType;
    }

    public ListCustomAgentRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListCustomAgentRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListCustomAgentRequest setQueryAllReleased(Boolean queryAllReleased) {
        this.queryAllReleased = queryAllReleased;
        return this;
    }
    public Boolean getQueryAllReleased() {
        return this.queryAllReleased;
    }

    public ListCustomAgentRequest setSearchKey(String searchKey) {
        this.searchKey = searchKey;
        return this;
    }
    public String getSearchKey() {
        return this.searchKey;
    }

    public ListCustomAgentRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListCustomAgentRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
