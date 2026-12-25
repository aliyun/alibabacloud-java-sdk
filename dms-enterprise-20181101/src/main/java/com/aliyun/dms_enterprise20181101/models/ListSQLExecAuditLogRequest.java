// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ListSQLExecAuditLogRequest extends TeaModel {
    /**
     * <p>The end time of the operation.</p>
     * <blockquote>
     * <p>You can enter a fuzzy end time. The time format is YYYY-MM-DD hh:mm:ss. Keep the interval between the start time and the end time within one day to facilitate paginated retrieval and improve efficiency.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2021-11-08 11:00:00</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The execution status. Valid values:</p>
     * <ul>
     * <li><strong>-1</strong>: Execution failed.</li>
     * <li><strong>0</strong>: Not executed.</li>
     * <li><strong>2</strong>: Executing.</li>
     * <li><strong>-2</strong>: Canceled.</li>
     * <li><strong>1</strong>: Execution succeeded.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ExecState")
    public String execState;

    /**
     * <p>The nickname of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>test_OpUserName</p>
     */
    @NameInMap("OpUserName")
    public String opUserName;

    /**
     * <p>The starting page number. Enter a valid page number. If the page number exceeds the total number of pages, the total number of records may not be 0, but the operation audit log list may be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The search name.</p>
     * <blockquote>
     * <p>You can enter a database name as the search name. For instance-level SQL operations, you can enter an instance name.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>test_SearchName</p>
     */
    @NameInMap("SearchName")
    public String searchName;

    /**
     * <p>The SQL type. Valid values for common SQL types:</p>
     * <ul>
     * <li><strong>SELECT</strong>: Query.</li>
     * <li><strong>INSERT</strong>: Insert.</li>
     * <li><strong>DELETE</strong>: Delete.</li>
     * <li><strong>CREATE_TABLE</strong>: Create a table.</li>
     * </ul>
     * <blockquote>
     * <p>You can view more SQL type values in <strong>Operation Audit</strong> &gt; <strong>SQL Type</strong> at the top of the console page.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>SELECT</p>
     */
    @NameInMap("SqlType")
    public String sqlType;

    /**
     * <p>The start time of the operation.</p>
     * <blockquote>
     * <p>You can enter a fuzzy start time. The time format is YYYY-MM-DD hh:mm:ss.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2021-11-08 11:04:00</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The tenant ID. You can call the <a href="https://help.aliyun.com/document_detail/198073.html">GetUserActiveTenant</a> operation to obtain the value of this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static ListSQLExecAuditLogRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSQLExecAuditLogRequest self = new ListSQLExecAuditLogRequest();
        return TeaModel.build(map, self);
    }

    public ListSQLExecAuditLogRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public ListSQLExecAuditLogRequest setExecState(String execState) {
        this.execState = execState;
        return this;
    }
    public String getExecState() {
        return this.execState;
    }

    public ListSQLExecAuditLogRequest setOpUserName(String opUserName) {
        this.opUserName = opUserName;
        return this;
    }
    public String getOpUserName() {
        return this.opUserName;
    }

    public ListSQLExecAuditLogRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListSQLExecAuditLogRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListSQLExecAuditLogRequest setSearchName(String searchName) {
        this.searchName = searchName;
        return this;
    }
    public String getSearchName() {
        return this.searchName;
    }

    public ListSQLExecAuditLogRequest setSqlType(String sqlType) {
        this.sqlType = sqlType;
        return this;
    }
    public String getSqlType() {
        return this.sqlType;
    }

    public ListSQLExecAuditLogRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public ListSQLExecAuditLogRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
