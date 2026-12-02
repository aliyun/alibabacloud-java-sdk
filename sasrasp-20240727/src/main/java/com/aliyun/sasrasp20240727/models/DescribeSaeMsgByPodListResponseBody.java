// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeSaeMsgByPodListResponseBody extends TeaModel {
    /**
     * <p>The list of RASP accessed states of the SAE instance pods.</p>
     */
    @NameInMap("PodAccessRaspList")
    public java.util.List<DescribeSaeMsgByPodListResponseBodyPodAccessRaspList> podAccessRaspList;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>DF0B5683-6BD3-5FDC-AC67-774F8414DF0A</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeSaeMsgByPodListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSaeMsgByPodListResponseBody self = new DescribeSaeMsgByPodListResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSaeMsgByPodListResponseBody setPodAccessRaspList(java.util.List<DescribeSaeMsgByPodListResponseBodyPodAccessRaspList> podAccessRaspList) {
        this.podAccessRaspList = podAccessRaspList;
        return this;
    }
    public java.util.List<DescribeSaeMsgByPodListResponseBodyPodAccessRaspList> getPodAccessRaspList() {
        return this.podAccessRaspList;
    }

    public DescribeSaeMsgByPodListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeSaeMsgByPodListResponseBodyPodAccessRaspList extends TeaModel {
        /**
         * <p>Indicates whether the pod is integrated with Runtime Application Self-Protection (RASP). Valid values:</p>
         * <ul>
         * <li>true: Integrated.</li>
         * <li>false: Not integrated.</li>
         * </ul>
         */
        @NameInMap("AccessRaspState")
        public Boolean accessRaspState;

        /**
         * <p>The pod UID of the SAE instance.</p>
         * 
         * <strong>example:</strong>
         * <p>pod-id-test</p>
         */
        @NameInMap("PodId")
        public String podId;

        public static DescribeSaeMsgByPodListResponseBodyPodAccessRaspList build(java.util.Map<String, ?> map) throws Exception {
            DescribeSaeMsgByPodListResponseBodyPodAccessRaspList self = new DescribeSaeMsgByPodListResponseBodyPodAccessRaspList();
            return TeaModel.build(map, self);
        }

        public DescribeSaeMsgByPodListResponseBodyPodAccessRaspList setAccessRaspState(Boolean accessRaspState) {
            this.accessRaspState = accessRaspState;
            return this;
        }
        public Boolean getAccessRaspState() {
            return this.accessRaspState;
        }

        public DescribeSaeMsgByPodListResponseBodyPodAccessRaspList setPodId(String podId) {
            this.podId = podId;
            return this;
        }
        public String getPodId() {
            return this.podId;
        }

    }

}
