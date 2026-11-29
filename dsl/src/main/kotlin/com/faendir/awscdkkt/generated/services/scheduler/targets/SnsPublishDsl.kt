package com.faendir.awscdkkt.generated.services.scheduler.targets

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.scheduler.targets.SnsPublish
import software.amazon.awscdk.services.sns.ITopic

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildSnsPublish(topic: ITopic, initializer: @AwsCdkDsl SnsPublish.Builder.() -> Unit = {}): SnsPublish = SnsPublish.Builder.create(topic).apply(initializer).build()
