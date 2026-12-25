// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class BackFillShrinkRequest extends TeaModel {
    /**
     * <p>The execution order of the data backfill task flow. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: descending order. Runs from the latest date to the earliest date.</li>
     * <li><strong>1</strong>: default value. Ascending order. Runs from the earliest date to the latest date.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Asc")
    public Boolean asc;

    /**
     * <p>The business time for data backfill. This parameter is required when you backfill data for a specified date.</p>
     * 
     * <strong>example:</strong>
     * <p>2022-01-14</p>
     */
    @NameInMap("BackFillDate")
    public String backFillDate;

    /**
     * <p>The start business time for data backfill. This parameter is required when you backfill data for a specified date range.</p>
     * 
     * <strong>example:</strong>
     * <p>2022-01-14</p>
     */
    @NameInMap("BackFillDateBegin")
    public String backFillDateBegin;

    /**
     * <p>The end business time for data backfill. This parameter is required when you backfill data for a specified date range.</p>
     * 
     * <strong>example:</strong>
     * <p>2022-09-29</p>
     */
    @NameInMap("BackFillDateEnd")
    public String backFillDateEnd;

    /**
     * <p>The ID of the task flow. You can obtain this parameter by calling the <a href="https://help.aliyun.com/document_detail/424565.html">ListTaskFlow</a> or <a href="https://help.aliyun.com/document_detail/426672.html">ListLhTaskFlowAndScenario</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>15***</p>
     */
    @NameInMap("DagId")
    public Long dagId;

    /**
     * <p>The filter condition. Specifies the list of node IDs in the task flow that do not require data backfill.</p>
     */
    @NameInMap("FilterNodeIds")
    public String filterNodeIdsShrink;

    /**
     * <p>The ID of the historical task flow.</p>
     * <blockquote>
     * <p>If you do not specify this parameter, the system automatically retrieves the ID of the most recently published task flow version. If no task flow has been published, the system cannot retrieve the task flow version ID, and the call fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>16***</p>
     */
    @NameInMap("HistoryDagId")
    public Long historyDagId;

    /**
     * <p>The data timestamp interval for data backfill. Unit: hours. Minimum value: 1. Default value: 24.</p>
     * 
     * <strong>example:</strong>
     * <p>24</p>
     */
    @NameInMap("Interval")
    public Integer interval;

    /**
     * <p>Specifies whether to run downstream nodes. Default value: true.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsTriggerSubTree")
    public Boolean isTriggerSubTree;

    /**
     * <p>The list of start node IDs for data backfill.</p>
     * <blockquote>
     * <p>If this parameter is not specified, the entire task flow is run.</p>
     * </blockquote>
     */
    @NameInMap("StartNodeIds")
    public String startNodeIdsShrink;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can find the tenant ID by hovering over the profile picture in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static BackFillShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        BackFillShrinkRequest self = new BackFillShrinkRequest();
        return TeaModel.build(map, self);
    }

    public BackFillShrinkRequest setAsc(Boolean asc) {
        this.asc = asc;
        return this;
    }
    public Boolean getAsc() {
        return this.asc;
    }

    public BackFillShrinkRequest setBackFillDate(String backFillDate) {
        this.backFillDate = backFillDate;
        return this;
    }
    public String getBackFillDate() {
        return this.backFillDate;
    }

    public BackFillShrinkRequest setBackFillDateBegin(String backFillDateBegin) {
        this.backFillDateBegin = backFillDateBegin;
        return this;
    }
    public String getBackFillDateBegin() {
        return this.backFillDateBegin;
    }

    public BackFillShrinkRequest setBackFillDateEnd(String backFillDateEnd) {
        this.backFillDateEnd = backFillDateEnd;
        return this;
    }
    public String getBackFillDateEnd() {
        return this.backFillDateEnd;
    }

    public BackFillShrinkRequest setDagId(Long dagId) {
        this.dagId = dagId;
        return this;
    }
    public Long getDagId() {
        return this.dagId;
    }

    public BackFillShrinkRequest setFilterNodeIdsShrink(String filterNodeIdsShrink) {
        this.filterNodeIdsShrink = filterNodeIdsShrink;
        return this;
    }
    public String getFilterNodeIdsShrink() {
        return this.filterNodeIdsShrink;
    }

    public BackFillShrinkRequest setHistoryDagId(Long historyDagId) {
        this.historyDagId = historyDagId;
        return this;
    }
    public Long getHistoryDagId() {
        return this.historyDagId;
    }

    public BackFillShrinkRequest setInterval(Integer interval) {
        this.interval = interval;
        return this;
    }
    public Integer getInterval() {
        return this.interval;
    }

    public BackFillShrinkRequest setIsTriggerSubTree(Boolean isTriggerSubTree) {
        this.isTriggerSubTree = isTriggerSubTree;
        return this;
    }
    public Boolean getIsTriggerSubTree() {
        return this.isTriggerSubTree;
    }

    public BackFillShrinkRequest setStartNodeIdsShrink(String startNodeIdsShrink) {
        this.startNodeIdsShrink = startNodeIdsShrink;
        return this;
    }
    public String getStartNodeIdsShrink() {
        return this.startNodeIdsShrink;
    }

    public BackFillShrinkRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
