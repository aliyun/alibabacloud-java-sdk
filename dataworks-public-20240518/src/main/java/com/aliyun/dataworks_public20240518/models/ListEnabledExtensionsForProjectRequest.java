// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListEnabledExtensionsForProjectRequest extends TeaModel {
    /**
     * <p>The extension point event code. You can obtain it from Extension.BindEventList returned by GetExtension, or see <a href="https://www.alibabacloud.com/help/en/dataworks/user-guide/formats-of-event-messages-sent-to-eventbridge">Extension point event codes</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>commit-file</p>
     */
    @NameInMap("EventCode")
    public String eventCode;

    /**
     * <p>The code type of the file, passed as a string. For example, pass 10 for an ODPS SQL node. If specified, the system filters the extensions based on the file type rules configured for the event. If not specified, file type filtering is skipped. For valid values, see <a href="https://www.alibabacloud.com/help/en/dataworks/user-guide/dataworks-nodes">Node types</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("FileType")
    public String fileType;

    /**
     * <p>The ID of the target workspace. The value must be a positive integer. You can view it in the workspace list in the DataWorks console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static ListEnabledExtensionsForProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        ListEnabledExtensionsForProjectRequest self = new ListEnabledExtensionsForProjectRequest();
        return TeaModel.build(map, self);
    }

    public ListEnabledExtensionsForProjectRequest setEventCode(String eventCode) {
        this.eventCode = eventCode;
        return this;
    }
    public String getEventCode() {
        return this.eventCode;
    }

    public ListEnabledExtensionsForProjectRequest setFileType(String fileType) {
        this.fileType = fileType;
        return this;
    }
    public String getFileType() {
        return this.fileType;
    }

    public ListEnabledExtensionsForProjectRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
