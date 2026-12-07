// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class ListAdOfficeSitesResponseBody extends TeaModel {
    /**
     * <p>The list of AD workspaces for the tenant.</p>
     */
    @NameInMap("AdOfficeSites")
    public java.util.List<ListAdOfficeSitesResponseBodyAdOfficeSites> adOfficeSites;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListAdOfficeSitesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAdOfficeSitesResponseBody self = new ListAdOfficeSitesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAdOfficeSitesResponseBody setAdOfficeSites(java.util.List<ListAdOfficeSitesResponseBodyAdOfficeSites> adOfficeSites) {
        this.adOfficeSites = adOfficeSites;
        return this;
    }
    public java.util.List<ListAdOfficeSitesResponseBodyAdOfficeSites> getAdOfficeSites() {
        return this.adOfficeSites;
    }

    public ListAdOfficeSitesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAdOfficeSitesResponseBodyAdOfficeSites extends TeaModel {
        /**
         * <p>The enterprise AD domain name associated with the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>ad.example.com</p>
         */
        @NameInMap("AdDomain")
        public String adDomain;

        /**
         * <p>The name of the AD workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>R&amp;D department workspace</p>
         */
        @NameInMap("AdName")
        public String adName;

        /**
         * <p>The region ID of the AD workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("AdRegionId")
        public String adRegionId;

        /**
         * <p>Indicates whether the AD workspace supports advanced features.</p>
         */
        @NameInMap("IsSupportAdvancedFeatures")
        public Boolean isSupportAdvancedFeatures;

        /**
         * <p>The ID of the AD workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou+dir-363353****</p>
         */
        @NameInMap("WorkspaceName")
        public String workspaceName;

        public static ListAdOfficeSitesResponseBodyAdOfficeSites build(java.util.Map<String, ?> map) throws Exception {
            ListAdOfficeSitesResponseBodyAdOfficeSites self = new ListAdOfficeSitesResponseBodyAdOfficeSites();
            return TeaModel.build(map, self);
        }

        public ListAdOfficeSitesResponseBodyAdOfficeSites setAdDomain(String adDomain) {
            this.adDomain = adDomain;
            return this;
        }
        public String getAdDomain() {
            return this.adDomain;
        }

        public ListAdOfficeSitesResponseBodyAdOfficeSites setAdName(String adName) {
            this.adName = adName;
            return this;
        }
        public String getAdName() {
            return this.adName;
        }

        public ListAdOfficeSitesResponseBodyAdOfficeSites setAdRegionId(String adRegionId) {
            this.adRegionId = adRegionId;
            return this;
        }
        public String getAdRegionId() {
            return this.adRegionId;
        }

        public ListAdOfficeSitesResponseBodyAdOfficeSites setIsSupportAdvancedFeatures(Boolean isSupportAdvancedFeatures) {
            this.isSupportAdvancedFeatures = isSupportAdvancedFeatures;
            return this;
        }
        public Boolean getIsSupportAdvancedFeatures() {
            return this.isSupportAdvancedFeatures;
        }

        public ListAdOfficeSitesResponseBodyAdOfficeSites setWorkspaceName(String workspaceName) {
            this.workspaceName = workspaceName;
            return this;
        }
        public String getWorkspaceName() {
            return this.workspaceName;
        }

    }

}
