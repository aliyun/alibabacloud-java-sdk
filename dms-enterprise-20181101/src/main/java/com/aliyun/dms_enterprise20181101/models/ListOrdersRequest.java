// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ListOrdersRequest extends TeaModel {
    /**
     * <p>The end time.</p>
     * 
     * <strong>example:</strong>
     * <p>2022-04-09 11:00:00</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The search type. If you do not specify this parameter, the system queries the tickets that you initiated (AS_COMMITTER) by default. Valid values:</p>
     * <ul>
     * <li><strong>AS_ADMIN</strong>: The ticket dashboard. This value requires the administrator role.</li>
     * <li><strong>AS_COMMITTER</strong>: the tickets that you initiated</li>
     * <li><strong>AS_HANDLER</strong>: the tickets pending your processing</li>
     * <li><strong>AS_OWNER</strong>: the tickets that you have processed</li>
     * <li><strong>AS_Related</strong>: the tickets related to you<blockquote>
     * <ul>
     * <li>Set this parameter to AS_ADMIN.</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>AS_COMMITTER</p>
     */
    @NameInMap("OrderResultType")
    public String orderResultType;

    /**
     * <p>The ticket status. Valid values:</p>
     * <ul>
     * <li><strong>ALL</strong>: all statuses</li>
     * <li><strong>FINISHED</strong>: finished</li>
     * <li><strong>RUNNING</strong>: running</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ALL</p>
     */
    @NameInMap("OrderStatus")
    public String orderStatus;

    /**
     * <p>The starting page number.</p>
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

    /**
     * <p>The ticket type. For valid values, see <a href="https://help.aliyun.com/document_detail/429109.html">PluginType parameter description</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>DC_COMMON</p>
     */
    @NameInMap("PluginType")
    public String pluginType;

    /**
     * <p>The search content.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("SearchContent")
    public String searchContent;

    /**
     * <p>The time search condition. Valid values:</p>
     * <ul>
     * <li><strong>CREATE_TIME</strong>: the creation time</li>
     * <li><strong>MODIFY_TIME</strong>: the modification time</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CREATE_TIME</p>
     */
    @NameInMap("SearchDateType")
    public String searchDateType;

    /**
     * <p>The start time.</p>
     * 
     * <strong>example:</strong>
     * <p>2022-04-08 11:00:00</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The tenant ID. You can call the <a href="https://help.aliyun.com/document_detail/198073.html">GetUserActiveTenant</a> or <a href="https://help.aliyun.com/document_detail/198074.html">ListUserTenants</a> operation to obtain the value of this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static ListOrdersRequest build(java.util.Map<String, ?> map) throws Exception {
        ListOrdersRequest self = new ListOrdersRequest();
        return TeaModel.build(map, self);
    }

    public ListOrdersRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public ListOrdersRequest setOrderResultType(String orderResultType) {
        this.orderResultType = orderResultType;
        return this;
    }
    public String getOrderResultType() {
        return this.orderResultType;
    }

    public ListOrdersRequest setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
        return this;
    }
    public String getOrderStatus() {
        return this.orderStatus;
    }

    public ListOrdersRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListOrdersRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListOrdersRequest setPluginType(String pluginType) {
        this.pluginType = pluginType;
        return this;
    }
    public String getPluginType() {
        return this.pluginType;
    }

    public ListOrdersRequest setSearchContent(String searchContent) {
        this.searchContent = searchContent;
        return this;
    }
    public String getSearchContent() {
        return this.searchContent;
    }

    public ListOrdersRequest setSearchDateType(String searchDateType) {
        this.searchDateType = searchDateType;
        return this;
    }
    public String getSearchDateType() {
        return this.searchDateType;
    }

    public ListOrdersRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public ListOrdersRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
