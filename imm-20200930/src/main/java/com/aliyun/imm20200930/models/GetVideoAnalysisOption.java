// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class GetVideoAnalysisOption extends TeaModel {
    @NameInMap("ChapterSummary")
    public Boolean chapterSummary;

    @NameInMap("Keyword")
    public Boolean keyword;

    @NameInMap("PPT")
    public Boolean PPT;

    @NameInMap("Question")
    public Boolean question;

    @NameInMap("Summary")
    public Boolean summary;

    @NameInMap("Transcript")
    public Boolean transcript;

    @NameInMap("TranscriptChapterSummary")
    public Boolean transcriptChapterSummary;

    @NameInMap("TranscriptSummary")
    public Boolean transcriptSummary;

    public static GetVideoAnalysisOption build(java.util.Map<String, ?> map) throws Exception {
        GetVideoAnalysisOption self = new GetVideoAnalysisOption();
        return TeaModel.build(map, self);
    }

    public GetVideoAnalysisOption setChapterSummary(Boolean chapterSummary) {
        this.chapterSummary = chapterSummary;
        return this;
    }
    public Boolean getChapterSummary() {
        return this.chapterSummary;
    }

    public GetVideoAnalysisOption setKeyword(Boolean keyword) {
        this.keyword = keyword;
        return this;
    }
    public Boolean getKeyword() {
        return this.keyword;
    }

    public GetVideoAnalysisOption setPPT(Boolean PPT) {
        this.PPT = PPT;
        return this;
    }
    public Boolean getPPT() {
        return this.PPT;
    }

    public GetVideoAnalysisOption setQuestion(Boolean question) {
        this.question = question;
        return this;
    }
    public Boolean getQuestion() {
        return this.question;
    }

    public GetVideoAnalysisOption setSummary(Boolean summary) {
        this.summary = summary;
        return this;
    }
    public Boolean getSummary() {
        return this.summary;
    }

    public GetVideoAnalysisOption setTranscript(Boolean transcript) {
        this.transcript = transcript;
        return this;
    }
    public Boolean getTranscript() {
        return this.transcript;
    }

    public GetVideoAnalysisOption setTranscriptChapterSummary(Boolean transcriptChapterSummary) {
        this.transcriptChapterSummary = transcriptChapterSummary;
        return this;
    }
    public Boolean getTranscriptChapterSummary() {
        return this.transcriptChapterSummary;
    }

    public GetVideoAnalysisOption setTranscriptSummary(Boolean transcriptSummary) {
        this.transcriptSummary = transcriptSummary;
        return this;
    }
    public Boolean getTranscriptSummary() {
        return this.transcriptSummary;
    }

}
