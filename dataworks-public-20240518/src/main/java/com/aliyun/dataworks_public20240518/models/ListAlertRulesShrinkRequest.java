// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListAlertRulesShrinkRequest extends TeaModel {
    /**
     * <p>Filters alert rules by name. Partial name matching is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>error_rule</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The Alibaba Cloud UID of the owner of the custom rule.</p>
     * 
     * <strong>example:</strong>
     * <p>1933790683****</p>
     */
    @NameInMap("Owner")
    public String owner;

    /**
     * <p>The page number. The minimum value is 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. The maximum value is 100.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The Alibaba Cloud UID of the alert recipient.</p>
     * 
     * <strong>example:</strong>
     * <p>1933790683****</p>
     */
    @NameInMap("Receiver")
    public String receiver;

    /**
     * <p>The list of scheduling task IDs.</p>
     */
    @NameInMap("TaskIds")
    public String taskIdsShrink;

    /**
     * <p>The list of alert trigger types.</p>
     */
    @NameInMap("Types")
    public String typesShrink;

    public static ListAlertRulesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAlertRulesShrinkRequest self = new ListAlertRulesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListAlertRulesShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ListAlertRulesShrinkRequest setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

    public ListAlertRulesShrinkRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListAlertRulesShrinkRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListAlertRulesShrinkRequest setReceiver(String receiver) {
        this.receiver = receiver;
        return this;
    }
    public String getReceiver() {
        return this.receiver;
    }

    public ListAlertRulesShrinkRequest setTaskIdsShrink(String taskIdsShrink) {
        this.taskIdsShrink = taskIdsShrink;
        return this;
    }
    public String getTaskIdsShrink() {
        return this.taskIdsShrink;
    }

    public ListAlertRulesShrinkRequest setTypesShrink(String typesShrink) {
        this.typesShrink = typesShrink;
        return this;
    }
    public String getTypesShrink() {
        return this.typesShrink;
    }

}
