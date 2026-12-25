// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetExtensionResponseBody extends TeaModel {
    /**
     * <p>The detailed information about the extension. This object may not be returned if the specified code does not exist.</p>
     */
    @NameInMap("Extension")
    public GetExtensionResponseBodyExtension extension;

    /**
     * <p>The unique identifier of the request. Provide this value when you troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>4BFA702A-9F6B-4ACF-81B5-0E6EF10EE822</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetExtensionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetExtensionResponseBody self = new GetExtensionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetExtensionResponseBody setExtension(GetExtensionResponseBodyExtension extension) {
        this.extension = extension;
        return this;
    }
    public GetExtensionResponseBodyExtension getExtension() {
        return this.extension;
    }

    public GetExtensionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetExtensionResponseBodyExtensionBindEventList extends TeaModel {
        /**
         * <p>The code of the extension point event. You can use this value as the EventCode parameter for ListEnabledExtensionsForProject.</p>
         * 
         * <strong>example:</strong>
         * <p>commit-file</p>
         */
        @NameInMap("EventCode")
        public String eventCode;

        /**
         * <p>The name of the extension point event.</p>
         * 
         * <strong>example:</strong>
         * <p>Pre-submission event for a file</p>
         */
        @NameInMap("EventName")
        public String eventName;

        public static GetExtensionResponseBodyExtensionBindEventList build(java.util.Map<String, ?> map) throws Exception {
            GetExtensionResponseBodyExtensionBindEventList self = new GetExtensionResponseBodyExtensionBindEventList();
            return TeaModel.build(map, self);
        }

        public GetExtensionResponseBodyExtensionBindEventList setEventCode(String eventCode) {
            this.eventCode = eventCode;
            return this;
        }
        public String getEventCode() {
            return this.eventCode;
        }

        public GetExtensionResponseBodyExtensionBindEventList setEventName(String eventName) {
            this.eventName = eventName;
            return this;
        }
        public String getEventName() {
            return this.eventName;
        }

    }

    public static class GetExtensionResponseBodyExtensionEventCategoryList extends TeaModel {
        /**
         * <p>The code of the event category. A single category can contain multiple extension point events.</p>
         * 
         * <strong>example:</strong>
         * <p>file-change</p>
         */
        @NameInMap("CategoryCode")
        public String categoryCode;

        /**
         * <p>The name of the event category.</p>
         * 
         * <strong>example:</strong>
         * <p>File change</p>
         */
        @NameInMap("CategoryName")
        public String categoryName;

        public static GetExtensionResponseBodyExtensionEventCategoryList build(java.util.Map<String, ?> map) throws Exception {
            GetExtensionResponseBodyExtensionEventCategoryList self = new GetExtensionResponseBodyExtensionEventCategoryList();
            return TeaModel.build(map, self);
        }

        public GetExtensionResponseBodyExtensionEventCategoryList setCategoryCode(String categoryCode) {
            this.categoryCode = categoryCode;
            return this;
        }
        public String getCategoryCode() {
            return this.categoryCode;
        }

        public GetExtensionResponseBodyExtensionEventCategoryList setCategoryName(String categoryName) {
            this.categoryName = categoryName;
            return this;
        }
        public String getCategoryName() {
            return this.categoryName;
        }

    }

    public static class GetExtensionResponseBodyExtension extends TeaModel {
        /**
         * <p>The list of extension point events bound to the extension.</p>
         */
        @NameInMap("BindEventList")
        public java.util.List<GetExtensionResponseBodyExtensionBindEventList> bindEventList;

        /**
         * <p>The URL of the details page configured by the extension developer to view check details.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/sql-check/details">https://example.com/sql-check/details</a></p>
         */
        @NameInMap("DetailUrl")
        public String detailUrl;

        /**
         * <p>The list of categories to which the events bound to the extension belong.</p>
         */
        @NameInMap("EventCategoryList")
        public java.util.List<GetExtensionResponseBodyExtensionEventCategoryList> eventCategoryList;

        /**
         * <p>The unique code of the extension. You can use this code to query details, or enable or disable the extension in a workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>a12bc3456789426e9f013ab456789def</p>
         */
        @NameInMap("ExtensionCode")
        public String extensionCode;

        /**
         * <p>The feature description of the extension.</p>
         * 
         * <strong>example:</strong>
         * <p>Checks whether the code complies with team specifications before an SQL file is submitted</p>
         */
        @NameInMap("ExtensionDesc")
        public String extensionDesc;

        /**
         * <p>The name of the extension.</p>
         * 
         * <strong>example:</strong>
         * <p>SQL submission specification check</p>
         */
        @NameInMap("ExtensionName")
        public String extensionName;

        /**
         * <p>The URL of the help documentation for the extension.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/sql-check/guide">https://example.com/sql-check/guide</a></p>
         */
        @NameInMap("HelpDocUrl")
        public String helpDocUrl;

        /**
         * <p>The extension options defined by the developer, represented as a JSON string. For more information, see <a href="https://www.alibabacloud.com/help/en/dataworks/user-guide/define-options-for-an-extension">Define options for an extension</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;object&quot;,&quot;properties&quot;:{&quot;maxLength&quot;:{&quot;type&quot;:&quot;string&quot;,&quot;title&quot;:&quot;Maximum SQL length&quot;,&quot;x-decorator&quot;:&quot;FormItem&quot;,&quot;x-component&quot;:&quot;Input&quot;}}}</p>
         */
        @NameInMap("OptionSetting")
        public String optionSetting;

        /**
         * <p>The parameter settings of the extension, which can be used to limit the scope of application. For more information, see <a href="https://www.alibabacloud.com/help/en/dataworks/user-guide/configure-extension-parameters">Configure extension parameters</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>extension.project.disabled=123458</p>
         */
        @NameInMap("ParameterSetting")
        public String parameterSetting;

        /**
         * <p>The ID of the test workspace specified during extension registration. To check whether the extension applies in a workspace, use the ID of the target workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>123457</p>
         */
        @NameInMap("ProjectTesting")
        public Long projectTesting;

        /**
         * <p>The status of the extension. Valid values:</p>
         * <ul>
         * <li>0: testing.</li>
         * <li>1: online.</li>
         * <li>2: disabled.</li>
         * <li>3: invalid.</li>
         * <li>4: pending approval.</li>
         * <li>5: approved.</li>
         * <li>6: rejected.
         * To check whether the extension is enabled in a workspace, call the ListEnabledExtensionsForProject operation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        public static GetExtensionResponseBodyExtension build(java.util.Map<String, ?> map) throws Exception {
            GetExtensionResponseBodyExtension self = new GetExtensionResponseBodyExtension();
            return TeaModel.build(map, self);
        }

        public GetExtensionResponseBodyExtension setBindEventList(java.util.List<GetExtensionResponseBodyExtensionBindEventList> bindEventList) {
            this.bindEventList = bindEventList;
            return this;
        }
        public java.util.List<GetExtensionResponseBodyExtensionBindEventList> getBindEventList() {
            return this.bindEventList;
        }

        public GetExtensionResponseBodyExtension setDetailUrl(String detailUrl) {
            this.detailUrl = detailUrl;
            return this;
        }
        public String getDetailUrl() {
            return this.detailUrl;
        }

        public GetExtensionResponseBodyExtension setEventCategoryList(java.util.List<GetExtensionResponseBodyExtensionEventCategoryList> eventCategoryList) {
            this.eventCategoryList = eventCategoryList;
            return this;
        }
        public java.util.List<GetExtensionResponseBodyExtensionEventCategoryList> getEventCategoryList() {
            return this.eventCategoryList;
        }

        public GetExtensionResponseBodyExtension setExtensionCode(String extensionCode) {
            this.extensionCode = extensionCode;
            return this;
        }
        public String getExtensionCode() {
            return this.extensionCode;
        }

        public GetExtensionResponseBodyExtension setExtensionDesc(String extensionDesc) {
            this.extensionDesc = extensionDesc;
            return this;
        }
        public String getExtensionDesc() {
            return this.extensionDesc;
        }

        public GetExtensionResponseBodyExtension setExtensionName(String extensionName) {
            this.extensionName = extensionName;
            return this;
        }
        public String getExtensionName() {
            return this.extensionName;
        }

        public GetExtensionResponseBodyExtension setHelpDocUrl(String helpDocUrl) {
            this.helpDocUrl = helpDocUrl;
            return this;
        }
        public String getHelpDocUrl() {
            return this.helpDocUrl;
        }

        public GetExtensionResponseBodyExtension setOptionSetting(String optionSetting) {
            this.optionSetting = optionSetting;
            return this;
        }
        public String getOptionSetting() {
            return this.optionSetting;
        }

        public GetExtensionResponseBodyExtension setParameterSetting(String parameterSetting) {
            this.parameterSetting = parameterSetting;
            return this;
        }
        public String getParameterSetting() {
            return this.parameterSetting;
        }

        public GetExtensionResponseBodyExtension setProjectTesting(Long projectTesting) {
            this.projectTesting = projectTesting;
            return this;
        }
        public Long getProjectTesting() {
            return this.projectTesting;
        }

        public GetExtensionResponseBodyExtension setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

    }

}
