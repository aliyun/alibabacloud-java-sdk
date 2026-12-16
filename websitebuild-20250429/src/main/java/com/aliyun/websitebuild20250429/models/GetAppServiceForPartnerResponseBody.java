// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAppServiceForPartnerResponseBody extends TeaModel {
    /**
     * <p>The details of the queried original design service order, including the business ID, status, and delivery flow association.</p>
     */
    @NameInMap("Module")
    public GetAppServiceForPartnerResponseBodyModule module;

    /**
     * <p>The unique identifier of the OpenAPI request, used for log troubleshooting and joint debugging.</p>
     * 
     * <strong>example:</strong>
     * <p>4F795B1E-6214-4B2F-8D98-308C1CD0A6DA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetAppServiceForPartnerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAppServiceForPartnerResponseBody self = new GetAppServiceForPartnerResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAppServiceForPartnerResponseBody setModule(GetAppServiceForPartnerResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public GetAppServiceForPartnerResponseBodyModule getModule() {
        return this.module;
    }

    public GetAppServiceForPartnerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAppServiceForPartnerResponseBodyModuleProfile extends TeaModel {
        /**
         * <p>The design delivery version recorded when the design service was purchased. Partners use this version to identify the delivery rules of the order.</p>
         * 
         * <strong>example:</strong>
         * <p>V2.0</p>
         */
        @NameInMap("DesignDeliveryVersion")
        public String designDeliveryVersion;

        /**
         * <p>The design type code recorded in the original service order.</p>
         * 
         * <strong>example:</strong>
         * <p>home</p>
         */
        @NameInMap("DesignType")
        public String designType;

        /**
         * <p>The service specification code recorded in the original service order.</p>
         * 
         * <strong>example:</strong>
         * <p>basic</p>
         */
        @NameInMap("ServiceSpec")
        public String serviceSpec;

        public static GetAppServiceForPartnerResponseBodyModuleProfile build(java.util.Map<String, ?> map) throws Exception {
            GetAppServiceForPartnerResponseBodyModuleProfile self = new GetAppServiceForPartnerResponseBodyModuleProfile();
            return TeaModel.build(map, self);
        }

        public GetAppServiceForPartnerResponseBodyModuleProfile setDesignDeliveryVersion(String designDeliveryVersion) {
            this.designDeliveryVersion = designDeliveryVersion;
            return this;
        }
        public String getDesignDeliveryVersion() {
            return this.designDeliveryVersion;
        }

        public GetAppServiceForPartnerResponseBodyModuleProfile setDesignType(String designType) {
            this.designType = designType;
            return this;
        }
        public String getDesignType() {
            return this.designType;
        }

        public GetAppServiceForPartnerResponseBodyModuleProfile setServiceSpec(String serviceSpec) {
            this.serviceSpec = serviceSpec;
            return this;
        }
        public String getServiceSpec() {
            return this.serviceSpec;
        }

    }

    public static class GetAppServiceForPartnerResponseBodyModule extends TeaModel {
        /**
         * <p>The ID of the original Wanxiaozhi design service order.</p>
         * 
         * <strong>example:</strong>
         * <p>WD20261218000000000001</p>
         */
        @NameInMap("BizId")
        public String bizId;

        /**
         * <p>The expiration time of the original design service order. The format is yyyy-MM-dd HH:mm:ss. The string does not contain a time zone offset.</p>
         * 
         * <strong>example:</strong>
         * <p>2027-01-18 09:00:00</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>The ESP service production business ID of the original design service.</p>
         * 
         * <strong>example:</strong>
         * <p>P20261218000000000001</p>
         */
        @NameInMap("EspBizId")
        public String espBizId;

        /**
         * <p>The ID of the website instance bound to the original design service order.</p>
         * 
         * <strong>example:</strong>
         * <p>WS20261218000000000001</p>
         */
        @NameInMap("InstanceBizId")
        public String instanceBizId;

        /**
         * <p>The service name recorded in the original service order.</p>
         * 
         * <strong>example:</strong>
         * <p>Website design service</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The design type, specifications, and delivery version written to the original service order when the order was placed.</p>
         */
        @NameInMap("Profile")
        public GetAppServiceForPartnerResponseBodyModuleProfile profile;

        /**
         * <p>The ID of the delivery flow saved by Wanxiaozhi. This value may be empty if the synchronization is not completed.</p>
         * 
         * <strong>example:</strong>
         * <p>flow-design-7291</p>
         */
        @NameInMap("Slug")
        public String slug;

        /**
         * <p>The effective period of the original design service order. The format is yyyy-MM-dd HH:mm:ss. The character string does not contain a time zone offset.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 09:00:00</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        /**
         * <p>The status of the original design service order. Valid values:</p>
         * <ul>
         * <li>in_service: The service is in progress.</li>
         * <li>finished: The service is completed.</li>
         * <li>expired: The service has expired.</li>
         * <li>released: The service is released.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>in_service</p>
         */
        @NameInMap("Status")
        public String status;

        public static GetAppServiceForPartnerResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            GetAppServiceForPartnerResponseBodyModule self = new GetAppServiceForPartnerResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public GetAppServiceForPartnerResponseBodyModule setBizId(String bizId) {
            this.bizId = bizId;
            return this;
        }
        public String getBizId() {
            return this.bizId;
        }

        public GetAppServiceForPartnerResponseBodyModule setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public GetAppServiceForPartnerResponseBodyModule setEspBizId(String espBizId) {
            this.espBizId = espBizId;
            return this;
        }
        public String getEspBizId() {
            return this.espBizId;
        }

        public GetAppServiceForPartnerResponseBodyModule setInstanceBizId(String instanceBizId) {
            this.instanceBizId = instanceBizId;
            return this;
        }
        public String getInstanceBizId() {
            return this.instanceBizId;
        }

        public GetAppServiceForPartnerResponseBodyModule setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAppServiceForPartnerResponseBodyModule setProfile(GetAppServiceForPartnerResponseBodyModuleProfile profile) {
            this.profile = profile;
            return this;
        }
        public GetAppServiceForPartnerResponseBodyModuleProfile getProfile() {
            return this.profile;
        }

        public GetAppServiceForPartnerResponseBodyModule setSlug(String slug) {
            this.slug = slug;
            return this;
        }
        public String getSlug() {
            return this.slug;
        }

        public GetAppServiceForPartnerResponseBodyModule setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public GetAppServiceForPartnerResponseBodyModule setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
