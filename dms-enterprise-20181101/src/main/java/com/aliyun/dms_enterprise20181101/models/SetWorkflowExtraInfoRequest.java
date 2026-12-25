// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class SetWorkflowExtraInfoRequest extends TeaModel {
    /**
     * <p>Specifies whether to display the Add Approver button in the DMS ticket approval area when a third-party approval flow is used to approve tickets. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong> (default): The Add Approver button is displayed in the DMS console.</p>
     * </li>
     * <li><p><strong>false</strong>: The Add Approver button is not displayed in the DMS ticket approval area.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RenderAddApprovalNode")
    public Boolean renderAddApprovalNode;

    /**
     * <p>Specifies whether to display the Approve button in the DMS ticket approval area when a third-party approval flow is used to approve tickets. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong> (default): The Approve button is displayed in the DMS console.</p>
     * </li>
     * <li><p><strong>false</strong>: The Approve button is not displayed in the DMS ticket approval area.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("RenderAgree")
    public Boolean renderAgree;

    /**
     * <p>Specifies whether to display the Cancel button in the DMS ticket approval area when a third-party approval flow is used to approve tickets. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong> (default): The Cancel button is displayed in the DMS ticket approval area.</p>
     * </li>
     * <li><p><strong>false</strong>: The Cancel button is not displayed in the DMS ticket approval area.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("RenderCancel")
    public Boolean renderCancel;

    /**
     * <p>Specifies whether to display the Reject button in the DMS ticket approval area when a third-party approval flow is used to approve tickets. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong> (default): The Reject button is displayed in the DMS console.</p>
     * </li>
     * <li><p><strong>false</strong>: The Reject button is not displayed in the DMS ticket approval area.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RenderReject")
    public Boolean renderReject;

    /**
     * <p>Specifies whether to display the Transfer button in the DMS ticket approval area when a third-party approval flow is used to approve tickets. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong> (default): The Transfer button is displayed in the DMS console.</p>
     * </li>
     * <li><p><strong>false</strong>: The Transfer button is not displayed in the DMS ticket approval area.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("RenderTransfer")
    public Boolean renderTransfer;

    /**
     * <p>The comment on the third-party approval flow.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("ThirdpartyWorkflowComment")
    public String thirdpartyWorkflowComment;

    /**
     * <p>The URL of the third-party approval flow.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://xxx">https://xxx</a></p>
     */
    @NameInMap("ThirdpartyWorkflowUrl")
    public String thirdpartyWorkflowUrl;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can obtain the tenant ID by moving the pointer over the profile picture in the upper-right corner of the DMS console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    /**
     * <p>The ID of the approval flow. You can call the <a href="https://help.aliyun.com/document_detail/144642.html">GetOrderBaseInfo</a> operation to obtain the value of this parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>184****</p>
     */
    @NameInMap("WorkflowInstanceId")
    public Long workflowInstanceId;

    public static SetWorkflowExtraInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        SetWorkflowExtraInfoRequest self = new SetWorkflowExtraInfoRequest();
        return TeaModel.build(map, self);
    }

    public SetWorkflowExtraInfoRequest setRenderAddApprovalNode(Boolean renderAddApprovalNode) {
        this.renderAddApprovalNode = renderAddApprovalNode;
        return this;
    }
    public Boolean getRenderAddApprovalNode() {
        return this.renderAddApprovalNode;
    }

    public SetWorkflowExtraInfoRequest setRenderAgree(Boolean renderAgree) {
        this.renderAgree = renderAgree;
        return this;
    }
    public Boolean getRenderAgree() {
        return this.renderAgree;
    }

    public SetWorkflowExtraInfoRequest setRenderCancel(Boolean renderCancel) {
        this.renderCancel = renderCancel;
        return this;
    }
    public Boolean getRenderCancel() {
        return this.renderCancel;
    }

    public SetWorkflowExtraInfoRequest setRenderReject(Boolean renderReject) {
        this.renderReject = renderReject;
        return this;
    }
    public Boolean getRenderReject() {
        return this.renderReject;
    }

    public SetWorkflowExtraInfoRequest setRenderTransfer(Boolean renderTransfer) {
        this.renderTransfer = renderTransfer;
        return this;
    }
    public Boolean getRenderTransfer() {
        return this.renderTransfer;
    }

    public SetWorkflowExtraInfoRequest setThirdpartyWorkflowComment(String thirdpartyWorkflowComment) {
        this.thirdpartyWorkflowComment = thirdpartyWorkflowComment;
        return this;
    }
    public String getThirdpartyWorkflowComment() {
        return this.thirdpartyWorkflowComment;
    }

    public SetWorkflowExtraInfoRequest setThirdpartyWorkflowUrl(String thirdpartyWorkflowUrl) {
        this.thirdpartyWorkflowUrl = thirdpartyWorkflowUrl;
        return this;
    }
    public String getThirdpartyWorkflowUrl() {
        return this.thirdpartyWorkflowUrl;
    }

    public SetWorkflowExtraInfoRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

    public SetWorkflowExtraInfoRequest setWorkflowInstanceId(Long workflowInstanceId) {
        this.workflowInstanceId = workflowInstanceId;
        return this;
    }
    public Long getWorkflowInstanceId() {
        return this.workflowInstanceId;
    }

}
