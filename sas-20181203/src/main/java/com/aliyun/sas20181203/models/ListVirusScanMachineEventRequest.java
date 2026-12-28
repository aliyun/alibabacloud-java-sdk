// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListVirusScanMachineEventRequest extends TeaModel {
    /**
     * <p>The page number of the current page for paging in a paged query.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The language of the request and response messages. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The ID of the task generated when you handle alerts.</p>
     * <blockquote>
     * <p>You can call the <a href="~~OperateVirusEvents~~">OperateVirusEvents</a> operation to handle alerts and obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>233886xx</p>
     */
    @NameInMap("OperateTaskId")
    public String operateTaskId;

    /**
     * <p>The maximum number of entries to return on each page for paging in a paged query.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the member accounts of the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The UUID of the server.</p>
     * 
     * <strong>example:</strong>
     * <p>a6931624-c43e-4323-9128-a6be6ffdxxxx</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static ListVirusScanMachineEventRequest build(java.util.Map<String, ?> map) throws Exception {
        ListVirusScanMachineEventRequest self = new ListVirusScanMachineEventRequest();
        return TeaModel.build(map, self);
    }

    public ListVirusScanMachineEventRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListVirusScanMachineEventRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListVirusScanMachineEventRequest setOperateTaskId(String operateTaskId) {
        this.operateTaskId = operateTaskId;
        return this;
    }
    public String getOperateTaskId() {
        return this.operateTaskId;
    }

    public ListVirusScanMachineEventRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListVirusScanMachineEventRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ListVirusScanMachineEventRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
