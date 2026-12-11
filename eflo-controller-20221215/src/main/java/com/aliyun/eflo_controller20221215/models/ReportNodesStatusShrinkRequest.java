// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class ReportNodesStatusShrinkRequest extends TeaModel {
    /**
     * <p>The description.</p>
     * 
     * <strong>example:</strong>
     * <p>dwd_mysql_lingwan_faxing_login_di</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The end time of the node exception. Specify the time in the ISO 8601 standard with the time zone. The format is yyyy-MM-ddTHH:mm:ss+0800.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-07-10T10:17:06</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The category of the exception. This parameter is required when Reason is set to HardwareError. Valid values:</br></p>
     * <ul>
     * <li>hardware-cpu-error: CPU failure.</br></li>
     * <li>hardware-gpu-error: GPU failure.</br></li>
     * <li>hardware-motherboard-error: Motherboard failure.</br></li>
     * <li>hardware-mem-error: Memory failure.</br></li>
     * <li>hardware-power-error: Power supply failure.</br></li>
     * <li>hardware-disk-error: Disk failure.</li>
     * <li>hardware-networkcard-error: NIC failure.</br></li>
     * <li>hardware-fan-error: Fan failure.</br></li>
     * <li>hardware-cable-error: Network cable failure.</br></li>
     * <li>others: Others.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>hardware-disk-error</p>
     */
    @NameInMap("IssueCategory")
    public String issueCategory;

    /**
     * <p>The list of nodes.</p>
     */
    @NameInMap("Nodes")
    public String nodesShrink;

    /**
     * <p>The impact of the exception on the Lingjun node. Valid values:</p>
     * <ul>
     * <li>HardwareError: A hardware exception occurs.</li>
     * <li>SoftwareError: A software exception occurs.</li>
     * <li>NetworkError: A network exception occurs.</li>
     * <li>Others: Other exceptions. If none of the preceding impact types apply, set Reason to Others and provide more information in Description.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SoftwareError</p>
     */
    @NameInMap("Reason")
    public String reason;

    /**
     * <p>The start time of the node exception. Specify the time in the ISO 8601 standard with the time zone. The format is yyyy-MM-ddTHH:mm:ss+0800. Note: This parameter is actually required. If it is not provided, the API returns a 400 InvalidParameter (field required) error.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-09-22T16:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    public static ReportNodesStatusShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ReportNodesStatusShrinkRequest self = new ReportNodesStatusShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ReportNodesStatusShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ReportNodesStatusShrinkRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public ReportNodesStatusShrinkRequest setIssueCategory(String issueCategory) {
        this.issueCategory = issueCategory;
        return this;
    }
    public String getIssueCategory() {
        return this.issueCategory;
    }

    public ReportNodesStatusShrinkRequest setNodesShrink(String nodesShrink) {
        this.nodesShrink = nodesShrink;
        return this;
    }
    public String getNodesShrink() {
        return this.nodesShrink;
    }

    public ReportNodesStatusShrinkRequest setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

    public ReportNodesStatusShrinkRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

}
