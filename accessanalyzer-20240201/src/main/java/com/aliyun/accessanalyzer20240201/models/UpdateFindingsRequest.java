// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class UpdateFindingsRequest extends TeaModel {
    /**
     * <p>The analyzer name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MyAnalyzer</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    /**
     * <p>The list of finding IDs to update.</p>
     */
    @NameInMap("FindingIds")
    public java.util.List<String> findingIds;

    /**
     * <p>Updates the status of all findings under the specified resource by resource ARN.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:oss:oss-cn-hangzhou:1234567890:my-bucket</p>
     */
    @NameInMap("ResourceArn")
    public String resourceArn;

    /**
     * <p>The target status to update to.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Archived</p>
     */
    @NameInMap("Status")
    public String status;

    public static UpdateFindingsRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateFindingsRequest self = new UpdateFindingsRequest();
        return TeaModel.build(map, self);
    }

    public UpdateFindingsRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    public UpdateFindingsRequest setFindingIds(java.util.List<String> findingIds) {
        this.findingIds = findingIds;
        return this;
    }
    public java.util.List<String> getFindingIds() {
        return this.findingIds;
    }

    public UpdateFindingsRequest setResourceArn(String resourceArn) {
        this.resourceArn = resourceArn;
        return this;
    }
    public String getResourceArn() {
        return this.resourceArn;
    }

    public UpdateFindingsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
