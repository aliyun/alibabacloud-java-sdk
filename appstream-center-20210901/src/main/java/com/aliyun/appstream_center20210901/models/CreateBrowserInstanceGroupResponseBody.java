// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class CreateBrowserInstanceGroupResponseBody extends TeaModel {
    /**
     * <p>The creation result of the cloud browser group, including the resource ID and order ID.</p>
     */
    @NameInMap("BrowserInstanceGroupModel")
    public CreateBrowserInstanceGroupResponseBodyBrowserInstanceGroupModel browserInstanceGroupModel;

    /**
     * <p>The unique ID of the request, which can be used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateBrowserInstanceGroupResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateBrowserInstanceGroupResponseBody self = new CreateBrowserInstanceGroupResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateBrowserInstanceGroupResponseBody setBrowserInstanceGroupModel(CreateBrowserInstanceGroupResponseBodyBrowserInstanceGroupModel browserInstanceGroupModel) {
        this.browserInstanceGroupModel = browserInstanceGroupModel;
        return this;
    }
    public CreateBrowserInstanceGroupResponseBodyBrowserInstanceGroupModel getBrowserInstanceGroupModel() {
        return this.browserInstanceGroupModel;
    }

    public CreateBrowserInstanceGroupResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateBrowserInstanceGroupResponseBodyBrowserInstanceGroupModel extends TeaModel {
        /**
         * <p>The ID of the newly created cloud browser group. The return of this ID does not indicate that the resource is ready.</p>
         * 
         * <strong>example:</strong>
         * <p>big-0bz55ixxxxx9xi9w9</p>
         */
        @NameInMap("BrowserInstanceGroupId")
        public String browserInstanceGroupId;

        /**
         * <p>The ID of the order generated for this creation.</p>
         * 
         * <strong>example:</strong>
         * <p>12345****</p>
         */
        @NameInMap("OrderId")
        public String orderId;

        public static CreateBrowserInstanceGroupResponseBodyBrowserInstanceGroupModel build(java.util.Map<String, ?> map) throws Exception {
            CreateBrowserInstanceGroupResponseBodyBrowserInstanceGroupModel self = new CreateBrowserInstanceGroupResponseBodyBrowserInstanceGroupModel();
            return TeaModel.build(map, self);
        }

        public CreateBrowserInstanceGroupResponseBodyBrowserInstanceGroupModel setBrowserInstanceGroupId(String browserInstanceGroupId) {
            this.browserInstanceGroupId = browserInstanceGroupId;
            return this;
        }
        public String getBrowserInstanceGroupId() {
            return this.browserInstanceGroupId;
        }

        public CreateBrowserInstanceGroupResponseBodyBrowserInstanceGroupModel setOrderId(String orderId) {
            this.orderId = orderId;
            return this;
        }
        public String getOrderId() {
            return this.orderId;
        }

    }

}
