// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127.models;

import com.aliyun.tea.*;

public class ChatResponseBody extends TeaModel {
    /**
     * <p>After HTTP audio output is enabled, the complete JSON can return audio frames in <code>audioFrames</code>. When <code>type</code> is <code>audio</code>, <code>data</code> is Base64 audio data, and <code>last</code> is a Boolean identifier for the final frame. When <code>type</code> is <code>error</code>, it may contain <code>code</code>, <code>requestId</code>, and <code>message</code>. It can be empty or omitted when no audio is present.</p>
     */
    @NameInMap("audioFrames")
    public java.util.List<ChatResponseBodyAudioFrames> audioFrames;

    /**
     * <p>The information used to associate the response frame with the original business request and session.</p>
     */
    @NameInMap("communication")
    public ChatResponseBodyCommunication communication;

    /**
     * <p>The optional business object. Fields appear based on the actual response. For single-frame HTTP audio responses, the <code>data</code> field may directly be a Base64 string. For the complete polymorphic audio structure, refer to the API description. Clients must not assume that all fixed fields are present.</p>
     */
    @NameInMap("data")
    public ChatResponseBodyData data;

    /**
     * <p>The optional error object. If it appears, handle it as a failure. During the preparation phase, an error HTTP status code and JSON can be returned. For identified business errors, HTTP 200 can be retained, and an error final frame can be used after the first SSE frame is submitted. Prioritize associating with the HTTP <code>X-Request-Id</code>.</p>
     */
    @NameInMap("error")
    public ChatResponseBodyError error;

    /**
     * <p>The optional string or numeric value. A successful business response may return the number 0. Non-zero or failure codes are treated as errors. The absence of this field does not automatically indicate a failure. You must comprehensively evaluate the error, HTTP status, and stream end frame.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("errorCode")
    public Object errorCode;

    /**
     * <p>The description corresponding to the top-level business status code in the response.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The optional business request correlation ID at the top level of the response. The POP request ID is provided by the <code>x-acs-request-id</code> response header.</p>
     * 
     * <strong>example:</strong>
     * <p>req-example-001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ChatResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ChatResponseBody self = new ChatResponseBody();
        return TeaModel.build(map, self);
    }

    public ChatResponseBody setAudioFrames(java.util.List<ChatResponseBodyAudioFrames> audioFrames) {
        this.audioFrames = audioFrames;
        return this;
    }
    public java.util.List<ChatResponseBodyAudioFrames> getAudioFrames() {
        return this.audioFrames;
    }

    public ChatResponseBody setCommunication(ChatResponseBodyCommunication communication) {
        this.communication = communication;
        return this;
    }
    public ChatResponseBodyCommunication getCommunication() {
        return this.communication;
    }

    public ChatResponseBody setData(ChatResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ChatResponseBodyData getData() {
        return this.data;
    }

    public ChatResponseBody setError(ChatResponseBodyError error) {
        this.error = error;
        return this;
    }
    public ChatResponseBodyError getError() {
        return this.error;
    }

    public ChatResponseBody setErrorCode(Object errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public Object getErrorCode() {
        return this.errorCode;
    }

    public ChatResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ChatResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ChatResponseBodyAudioFrames extends TeaModel {
        /**
         * <p>The error code that may be provided when audio processing fails.</p>
         * 
         * <strong>example:</strong>
         * <p>DOWNSTREAM_ERROR</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The Base64 data of the audio frame. The value for the final frame can be an empty string.</p>
         * 
         * <strong>example:</strong>
         * <p>SUQz</p>
         */
        @NameInMap("data")
        public String data;

        /**
         * <p>Specifies whether this is the last frame of the current audio stream.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("last")
        public Boolean last;

        /**
         * <p>The error description returned based on the actual error when audio processing fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Speech synthesis is temporarily unavailable</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>The ID used to associate the audio error with the current business request.</p>
         * 
         * <strong>example:</strong>
         * <p>req-example-001</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>The frame type. <code>audio</code> indicates audio, and <code>error</code> indicates processing failure.</p>
         * 
         * <strong>example:</strong>
         * <p>audio</p>
         */
        @NameInMap("type")
        public String type;

        public static ChatResponseBodyAudioFrames build(java.util.Map<String, ?> map) throws Exception {
            ChatResponseBodyAudioFrames self = new ChatResponseBodyAudioFrames();
            return TeaModel.build(map, self);
        }

        public ChatResponseBodyAudioFrames setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public ChatResponseBodyAudioFrames setData(String data) {
            this.data = data;
            return this;
        }
        public String getData() {
            return this.data;
        }

        public ChatResponseBodyAudioFrames setLast(Boolean last) {
            this.last = last;
            return this;
        }
        public Boolean getLast() {
            return this.last;
        }

        public ChatResponseBodyAudioFrames setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public ChatResponseBodyAudioFrames setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public ChatResponseBodyAudioFrames setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ChatResponseBodyCommunication extends TeaModel {
        /**
         * <p>The business request ID to which the current response belongs. When returned, it is consistent with <code>communication.requestId</code> in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>req-example-001</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>The optional integer that serves as the business response frame identifier. It can be 0 for gateway multi-frame aggregation. It does not represent a sequence number that can sort all network frames, nor is it a session or request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("responseId")
        public Long responseId;

        /**
         * <p>The customer session ID to which the current response belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>session-example-001</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        public static ChatResponseBodyCommunication build(java.util.Map<String, ?> map) throws Exception {
            ChatResponseBodyCommunication self = new ChatResponseBodyCommunication();
            return TeaModel.build(map, self);
        }

        public ChatResponseBodyCommunication setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public ChatResponseBodyCommunication setResponseId(Long responseId) {
            this.responseId = responseId;
            return this;
        }
        public Long getResponseId() {
            return this.responseId;
        }

        public ChatResponseBodyCommunication setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

    }

    public static class ChatResponseBodyDataExtraInfoInputResources extends TeaModel {
        /**
         * <p>The zero-based index, counted according to the original <code>content</code> array, including text blocks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("contentIndex")
        public Integer contentIndex;

        /**
         * <p>Returned when a file name is available.</p>
         * 
         * <strong>example:</strong>
         * <p>cat.png</p>
         */
        @NameInMap("fileName")
        public String fileName;

        /**
         * <p>The identifier of the input resource in the current round, used to associate the corresponding resource.</p>
         * 
         * <strong>example:</strong>
         * <p>ws_example_001</p>
         */
        @NameInMap("resourceId")
        public String resourceId;

        /**
         * <p>The resource type corresponding to the original content block.</p>
         * 
         * <strong>example:</strong>
         * <p>image</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The accessible URL of the input resource in the current round.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cdn.example.com/uploads/cat.png">https://cdn.example.com/uploads/cat.png</a></p>
         */
        @NameInMap("url")
        public String url;

        public static ChatResponseBodyDataExtraInfoInputResources build(java.util.Map<String, ?> map) throws Exception {
            ChatResponseBodyDataExtraInfoInputResources self = new ChatResponseBodyDataExtraInfoInputResources();
            return TeaModel.build(map, self);
        }

        public ChatResponseBodyDataExtraInfoInputResources setContentIndex(Integer contentIndex) {
            this.contentIndex = contentIndex;
            return this;
        }
        public Integer getContentIndex() {
            return this.contentIndex;
        }

        public ChatResponseBodyDataExtraInfoInputResources setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public ChatResponseBodyDataExtraInfoInputResources setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public ChatResponseBodyDataExtraInfoInputResources setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ChatResponseBodyDataExtraInfoInputResources setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class ChatResponseBodyDataExtraInfo extends TeaModel {
        /**
         * <p>Returned only when the response provides the processing results of the input resources in the current round.</p>
         */
        @NameInMap("inputResources")
        public java.util.List<ChatResponseBodyDataExtraInfoInputResources> inputResources;

        public static ChatResponseBodyDataExtraInfo build(java.util.Map<String, ?> map) throws Exception {
            ChatResponseBodyDataExtraInfo self = new ChatResponseBodyDataExtraInfo();
            return TeaModel.build(map, self);
        }

        public ChatResponseBodyDataExtraInfo setInputResources(java.util.List<ChatResponseBodyDataExtraInfoInputResources> inputResources) {
            this.inputResources = inputResources;
            return this;
        }
        public java.util.List<ChatResponseBodyDataExtraInfoInputResources> getInputResources() {
            return this.inputResources;
        }

    }

    public static class ChatResponseBodyDataMessagesMetaDataMultiLoad extends TeaModel {
        /**
         * <p>The optional content. The structure varies with the card type. Image-text cards may contain resources.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;list&quot;:[{&quot;imageUrl&quot;:&quot;<a href="https://images.example.com/cat.png%22%7D%5D%7D">https://images.example.com/cat.png&quot;}]}</a></p>
         */
        @NameInMap("content")
        public Object content;

        /**
         * <p>Associates with the card reference in the body. The same identifier represents the same card.</p>
         * 
         * <strong>example:</strong>
         * <p>image_waterfall_1</p>
         */
        @NameInMap("sourceSeq")
        public String sourceSeq;

        /**
         * <p>Selects the card display component based on the type.</p>
         * 
         * <strong>example:</strong>
         * <p>image_waterfall</p>
         */
        @NameInMap("type")
        public String type;

        public static ChatResponseBodyDataMessagesMetaDataMultiLoad build(java.util.Map<String, ?> map) throws Exception {
            ChatResponseBodyDataMessagesMetaDataMultiLoad self = new ChatResponseBodyDataMessagesMetaDataMultiLoad();
            return TeaModel.build(map, self);
        }

        public ChatResponseBodyDataMessagesMetaDataMultiLoad setContent(Object content) {
            this.content = content;
            return this;
        }
        public Object getContent() {
            return this.content;
        }

        public ChatResponseBodyDataMessagesMetaDataMultiLoad setSourceSeq(String sourceSeq) {
            this.sourceSeq = sourceSeq;
            return this;
        }
        public String getSourceSeq() {
            return this.sourceSeq;
        }

        public ChatResponseBodyDataMessagesMetaDataMultiLoad setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ChatResponseBodyDataMessagesMetaData extends TeaModel {
        /**
         * <p>The context title used to display the current process. For the processing status, see the <code>status</code> of the corresponding message.</p>
         * 
         * <strong>example:</strong>
         * <p>Issue analysis</p>
         */
        @NameInMap("barTitle")
        public String barTitle;

        /**
         * <p>The data structure varies with the module type. In <code>bar/progress</code>, the thinking process uses <code>body</code>, tools and completion prompts use <code>title</code>, and materials or images retrieved during the process use <code>docs</code> and <code>images</code> respectively. For complete keys and examples, refer to the integration guide.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;body&quot;:&quot;Analyzing the issue&quot;,&quot;status&quot;:&quot;processing&quot;}</p>
         */
        @NameInMap("content")
        public Object content;

        /**
         * <p>The list of structured content associated with the body, such as image-text cards, returned by message type.</p>
         */
        @NameInMap("multiLoad")
        public java.util.List<ChatResponseBodyDataMessagesMetaDataMultiLoad> multiLoad;

        /**
         * <p>Associates updates of the same module based on the current request and <code>sourceSeq</code>. A new complete snapshot replaces the old snapshot.</p>
         * 
         * <strong>example:</strong>
         * <p>thinking-1</p>
         */
        @NameInMap("sourceSeq")
        public String sourceSeq;

        /**
         * <p>The process module type, such as <code>bar_thinking</code>, <code>bar_tool</code>, <code>bar_think_finish</code>, <code>bar_ref_source_inline</code>, or <code>bar_image_inline</code>. Select the display component based on the actual type.</p>
         * 
         * <strong>example:</strong>
         * <p>bar_thinking</p>
         */
        @NameInMap("type")
        public String type;

        public static ChatResponseBodyDataMessagesMetaData build(java.util.Map<String, ?> map) throws Exception {
            ChatResponseBodyDataMessagesMetaData self = new ChatResponseBodyDataMessagesMetaData();
            return TeaModel.build(map, self);
        }

        public ChatResponseBodyDataMessagesMetaData setBarTitle(String barTitle) {
            this.barTitle = barTitle;
            return this;
        }
        public String getBarTitle() {
            return this.barTitle;
        }

        public ChatResponseBodyDataMessagesMetaData setContent(Object content) {
            this.content = content;
            return this;
        }
        public Object getContent() {
            return this.content;
        }

        public ChatResponseBodyDataMessagesMetaData setMultiLoad(java.util.List<ChatResponseBodyDataMessagesMetaDataMultiLoad> multiLoad) {
            this.multiLoad = multiLoad;
            return this;
        }
        public java.util.List<ChatResponseBodyDataMessagesMetaDataMultiLoad> getMultiLoad() {
            return this.multiLoad;
        }

        public ChatResponseBodyDataMessagesMetaData setSourceSeq(String sourceSeq) {
            this.sourceSeq = sourceSeq;
            return this;
        }
        public String getSourceSeq() {
            return this.sourceSeq;
        }

        public ChatResponseBodyDataMessagesMetaData setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ChatResponseBodyDataMessages extends TeaModel {
        /**
         * <p>The optional polymorphic content, parsed based on <code>mimeType</code>. The <code>multi_load/iframe</code> content is usually a cumulative text snapshot, and subsequent frames update the current content. Process and card messages are handled according to their respective types. Do not force-cast any <code>content</code> to a string.</p>
         * 
         * <strong>example:</strong>
         * <p>Image as follows [(image_waterfall_1)]</p>
         */
        @NameInMap("content")
        public Object content;

        /**
         * <p>The optional and extensible message metadata. Body messages can provide cards through <code>multiLoad</code>. Process messages can include <code>sourceSeq</code>, <code>type</code>, <code>barTitle</code>, and <code>content</code> based on the type, which are used to associate and display the corresponding content.</p>
         */
        @NameInMap("metaData")
        public ChatResponseBodyDataMessagesMetaData metaData;

        /**
         * <p>The message type. Parse the body, progress, and optional signals and follow-up questions based on this value. For common types, refer to the integration guide.</p>
         * 
         * <strong>example:</strong>
         * <p>multi_load/iframe</p>
         */
        @NameInMap("mimeType")
        public String mimeType;

        /**
         * <p>The optional message status, such as <code>processing</code> or <code>complete</code>. The <code>complete</code> status only ends this message and does not replace the SSE <code>event:complete</code>. Neither HTTP 200 nor a single message <code>complete</code> status is sufficient to determine the success of the entire stream.</p>
         * 
         * <strong>example:</strong>
         * <p>complete</p>
         */
        @NameInMap("status")
        public String status;

        public static ChatResponseBodyDataMessages build(java.util.Map<String, ?> map) throws Exception {
            ChatResponseBodyDataMessages self = new ChatResponseBodyDataMessages();
            return TeaModel.build(map, self);
        }

        public ChatResponseBodyDataMessages setContent(Object content) {
            this.content = content;
            return this;
        }
        public Object getContent() {
            return this.content;
        }

        public ChatResponseBodyDataMessages setMetaData(ChatResponseBodyDataMessagesMetaData metaData) {
            this.metaData = metaData;
            return this;
        }
        public ChatResponseBodyDataMessagesMetaData getMetaData() {
            return this.metaData;
        }

        public ChatResponseBodyDataMessages setMimeType(String mimeType) {
            this.mimeType = mimeType;
            return this;
        }
        public String getMimeType() {
            return this.mimeType;
        }

        public ChatResponseBodyDataMessages setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ChatResponseBodyData extends TeaModel {
        /**
         * <p>The optional business debugging information, which can be omitted or null. It may contain <code>intentLabel</code> in supported joint debugging scenarios. Read the specific structure and return timing based on the actual response.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;intentLabel&quot;:&quot;image_search&quot;}</p>
         */
        @NameInMap("debug")
        public Object debug;

        /**
         * <p>The optional extended information attached to the business response. <code>inputResources</code> is an array of processing results for the input resources in the current round. Elements may contain <code>contentIndex</code>, <code>type</code>, <code>resourceId</code>, <code>url</code>, and <code>fileName</code>. <code>contentIndex</code> is the zero-based index of the original message <code>content</code> array, and text blocks are also counted.</p>
         */
        @NameInMap("extraInfo")
        public ChatResponseBodyDataExtraInfo extraInfo;

        /**
         * <p>The optional array that may contain multiple body, process, or card messages. The <code>multi_load/iframe</code> text is a cumulative snapshot. Do not repeatedly concatenate the full text of each frame. Do not always fetch only <code>messages[0]</code>.</p>
         */
        @NameInMap("messages")
        public java.util.List<ChatResponseBodyDataMessages> messages;

        public static ChatResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ChatResponseBodyData self = new ChatResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ChatResponseBodyData setDebug(Object debug) {
            this.debug = debug;
            return this;
        }
        public Object getDebug() {
            return this.debug;
        }

        public ChatResponseBodyData setExtraInfo(ChatResponseBodyDataExtraInfo extraInfo) {
            this.extraInfo = extraInfo;
            return this;
        }
        public ChatResponseBodyDataExtraInfo getExtraInfo() {
            return this.extraInfo;
        }

        public ChatResponseBodyData setMessages(java.util.List<ChatResponseBodyDataMessages> messages) {
            this.messages = messages;
            return this;
        }
        public java.util.List<ChatResponseBodyDataMessages> getMessages() {
            return this.messages;
        }

    }

    public static class ChatResponseBodyError extends TeaModel {
        /**
         * <p>The optional error code, which can be a string or a number, indicating the specific error type of the service or agent. Programs should make judgments based on <code>code</code> rather than relying on the full text of <code>message</code>. A numeric business code of 500 does not necessarily mean the HTTP status is 500.</p>
         * 
         * <strong>example:</strong>
         * <p>INVALID_REQUEST</p>
         */
        @NameInMap("code")
        public Object code;

        /**
         * <p>The description text of the business error.</p>
         * 
         * <strong>example:</strong>
         * <p>Invalid request parameters</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>The business request correlation ID for failed calls, used to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>req-example-001</p>
         */
        @NameInMap("requestId")
        public String requestId;

        public static ChatResponseBodyError build(java.util.Map<String, ?> map) throws Exception {
            ChatResponseBodyError self = new ChatResponseBodyError();
            return TeaModel.build(map, self);
        }

        public ChatResponseBodyError setCode(Object code) {
            this.code = code;
            return this;
        }
        public Object getCode() {
            return this.code;
        }

        public ChatResponseBodyError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public ChatResponseBodyError setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

    }

}
