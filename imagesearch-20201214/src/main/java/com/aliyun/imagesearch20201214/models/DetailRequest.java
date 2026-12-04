// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imagesearch20201214.models;

import com.aliyun.tea.*;

public class DetailRequest extends TeaModel {
    /**
     * <p>The name of the Image Search instance. The name can be up to 20 characters in length.
     * If you have already purchased an Image Search instance, you can log on to the <a href="https://imagesearch.console.aliyun.com/">Image Search console</a> to view the name.
     * If you have not purchased an Image Search instance, refer to <a href="https://help.aliyun.com/document_detail/179178.html">Activate the service</a> and <a href="https://help.aliyun.com/document_detail/66569.html">Create an instance</a>.</p>
     * <blockquote>
     * <p>The instance name is not the instance ID. The instance name must be unique within a region. Pay attention to the difference when you use it.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>imagesearchName</p>
     */
    @NameInMap("InstanceName")
    public String instanceName;

    public static DetailRequest build(java.util.Map<String, ?> map) throws Exception {
        DetailRequest self = new DetailRequest();
        return TeaModel.build(map, self);
    }

    public DetailRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

}
