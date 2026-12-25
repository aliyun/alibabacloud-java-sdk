// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class PublishAndDeployTaskFlowRequest extends TeaModel {
    /**
     * <p>The task flow ID. You can obtain this parameter by calling the <a href="https://help.aliyun.com/document_detail/424565.html">ListTaskFlow</a> or <a href="https://help.aliyun.com/document_detail/426672.html">ListLhTaskFlowAndScenario</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>36***</p>
     */
    @NameInMap("DagId")
    public Long dagId;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can move the pointer over the profile picture in the upper-right corner of the console and view the tenant ID. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    /**
     * <p>The description of the task flow version.</p>
     * 
     * <strong>example:</strong>
     * <p>vc_test</p>
     */
    @NameInMap("VersionComments")
    public String versionComments;

    public static PublishAndDeployTaskFlowRequest build(java.util.Map<String, ?> map) throws Exception {
        PublishAndDeployTaskFlowRequest self = new PublishAndDeployTaskFlowRequest();
        return TeaModel.build(map, self);
    }

    public PublishAndDeployTaskFlowRequest setDagId(Long dagId) {
        this.dagId = dagId;
        return this;
    }
    public Long getDagId() {
        return this.dagId;
    }

    public PublishAndDeployTaskFlowRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

    public PublishAndDeployTaskFlowRequest setVersionComments(String versionComments) {
        this.versionComments = versionComments;
        return this;
    }
    public String getVersionComments() {
        return this.versionComments;
    }

}
