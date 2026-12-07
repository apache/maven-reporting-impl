/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package org.apache.maven.reporting;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConstructXrefLocationTest {

    @TempDir
    Path tempDir;

    private TestReport report;

    @BeforeEach
    void setUp() throws IOException {
        Path reports = Files.createDirectories(tempDir.resolve("reports"));
        report = new TestReport();
        report.outputDirectory = reports.toFile();
    }

    @Test
    void defaultXrefLocation() throws IOException {
        Files.createDirectories(tempDir.resolve("reports/xref"));
        Files.createDirectories(tempDir.resolve("reports/xref-test"));

        assertEquals("./xref", report.constructXrefLocation(null, false));
        assertEquals("./xref-test", report.constructXrefLocation(null, true));
    }

    @Test
    void customXrefLocationInsideOutputDirectory() throws IOException {
        File custom = Files.createDirectories(tempDir.resolve("reports/custom/xref-test"))
                .toFile();

        assertEquals("./custom/xref-test", report.constructXrefLocation(custom, true));
    }

    @Test
    void customXrefLocationOutsideOutputDirectory() throws IOException {
        File custom = Files.createDirectories(tempDir.resolve("custom-xref-test-location"))
                .toFile();

        // the link names the directory relative to the report, as maven-checkstyle-plugin expects
        assertEquals("./custom-xref-test-location", report.constructXrefLocation(custom, true));
    }

    private static class TestReport extends AbstractMavenReport {
        @Override
        @Deprecated
        public String getOutputName() {
            return getOutputPath();
        }

        @Override
        public String getOutputPath() {
            return "test";
        }

        @Override
        public String getName(Locale locale) {
            return "test";
        }

        @Override
        public String getDescription(Locale locale) {
            return "test";
        }

        @Override
        protected void executeReport(Locale locale) {}
    }
}
