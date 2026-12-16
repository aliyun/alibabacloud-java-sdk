// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CancelImageTestRequest extends TeaModel {
    /**
     * <p>The ID of the image for which you want to cancel the test.</p>
     * <ul>
     * <li>If you omit <code>ProcessId</code>, the current test of the image is canceled. You can call the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListImages">ListImages</a> operation to find the target image and confirm that <code>PagingInfo.ImageList[].PublishStage</code> is <code>Testing</code>.</li>
     * <li>If you specify <code>ProcessId</code>, the specified test execution is canceled. Use the <code>Data.ProcessId</code> value returned when you call the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/RunImageTest">RunImageTest</a> operation for the same image.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Custom_image_xxxx_xxxx</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The ID of the image test execution to cancel.</p>
     * 
     * <strong>example:</strong>
     * <p>582d4896-d224-413b-b883-239eeebe0bc5</p>
     */
    @NameInMap("ProcessId")
    public String processId;

    public static CancelImageTestRequest build(java.util.Map<String, ?> map) throws Exception {
        CancelImageTestRequest self = new CancelImageTestRequest();
        return TeaModel.build(map, self);
    }

    public CancelImageTestRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public CancelImageTestRequest setProcessId(String processId) {
        this.processId = processId;
        return this;
    }
    public String getProcessId() {
        return this.processId;
    }

}
