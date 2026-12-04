/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.hods.config

import play.api.Configuration
import uk.gov.hmrc.play.bootstrap.config.ServicesConfig

import java.time
import javax.inject.{ Inject, Singleton }
import scala.concurrent.duration.{ Duration, DurationInt }

@Singleton
class AppConfig @Inject() (val configuration: Configuration, servicesConfig: ServicesConfig) {

  lazy val citizenDetailsBaseUrl: String =
    servicesConfig.baseUrl("citizen-details")
  lazy val desBaseUrl: String = servicesConfig.baseUrl("nps-hod-des")
  lazy val desServiceKey: String =
    servicesConfig.getConfString("nps-hod-des.key", "local")
  lazy val desServiceEnvironment: String =
    servicesConfig.getConfString("nps-hod-des.environment", "local")

  lazy val hipBaseUrl: String = servicesConfig.baseUrl("nps-hod-hip")
  lazy val hipOriginatorId: String = servicesConfig.getConfString("nps-hod-hip.originator-id", "local")

  lazy val hipClientId: String = servicesConfig.getConfString("nps-hod-hip.client-id", "id-local")
  lazy val hipClientSecret: String = servicesConfig.getConfString("nps-hod-hip.client-secret", "secret-local")

  lazy val epsMessageRendererBaseUrl: String =
    servicesConfig.baseUrl("eps-message-renderer")
  lazy val inProgressRetryAfterProperty: time.Duration =
    configuration.underlying.getDuration("printSuppression.retryInProgressNotificationsAfter")
  lazy val retryFailedNotificationsAfter: time.Duration =
    configuration.underlying.getDuration("printSuppression.retryFailedAfter")
  private val defaultTTL: Duration = 365.days
  lazy val alertItemTTL: Duration = configuration
    .getOptional[Duration]("printSuppression.alertItemTTL")
    .getOrElse(defaultTTL)
}
