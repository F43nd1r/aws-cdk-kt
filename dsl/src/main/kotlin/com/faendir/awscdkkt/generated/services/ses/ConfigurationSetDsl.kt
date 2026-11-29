package com.faendir.awscdkkt.generated.services.ses

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ses.ConfigurationSet
import software.amazon.awscdk.services.ses.ConfigurationSetProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.configurationSet(id: String, initializer: @AwsCdkDsl ConfigurationSet.() -> Unit = {}): ConfigurationSet = ConfigurationSet(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.configurationSet(
  id: String,
  props: ConfigurationSetProps,
  initializer: @AwsCdkDsl ConfigurationSet.() -> Unit = {},
): ConfigurationSet = ConfigurationSet(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildConfigurationSet(id: String, initializer: @AwsCdkDsl ConfigurationSet.Builder.() -> Unit = {}): ConfigurationSet = ConfigurationSet.Builder.create(this, id).apply(initializer).build()
