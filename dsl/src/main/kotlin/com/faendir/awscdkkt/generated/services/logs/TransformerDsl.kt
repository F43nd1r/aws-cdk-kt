package com.faendir.awscdkkt.generated.services.logs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.logs.Transformer
import software.amazon.awscdk.services.logs.TransformerProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.transformer(
  id: String,
  props: TransformerProps,
  initializer: @AwsCdkDsl Transformer.() -> Unit = {},
): Transformer = Transformer(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildTransformer(id: String, initializer: @AwsCdkDsl Transformer.Builder.() -> Unit = {}): Transformer = Transformer.Builder.create(this, id).apply(initializer).build()
