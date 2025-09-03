
Gremlin {
	*new{
		arg make_buses = true, on_top = true;
		mainWindow(this, make_buses, on_top);
	}

	*mainWindow {
		arg make_buses = true, on_top = true;
		var mixerButton, lfoButton, reverbButton, reverb2Button, delayButton, filterButton, distortionButton;
		if(make_buses == true){
			this.makeBuses();
		};
		~gremMainWindow = Window.new("Gremlin", Rect(600, 400, 590, 115)).front.alwaysOnTop_(on_top).background_(Color(0.62, 0, 0));
		mixerButton = Button(~gremMainWindow, Rect(20, 30, 70, 70));
		mixerButton.states_([["", Color.black, Color(0.15, 0.15, 0.15)]]);
		mixerButton.action_({
			mixerWindow(this, on_top);
		});
		TextField(~gremMainWindow, Rect(20, 5, 70, 20)).string_("Mixer").background_(Color(0.325, 0.4, 0.5));
		lfoButton = Button(~gremMainWindow, Rect(100, 30, 70, 70));
		lfoButton.states = [["", Color.black, Color(0.15, 0.15, 0.15)]];
		lfoButton.action_({
			lfoWindow(this, on_top);
		});
		TextField(~gremMainWindow, Rect(100, 5, 70, 20)).string_("LFO").background_(Color(0.325, 0.4, 0.5));
		reverbButton = Button(~gremMainWindow, Rect(180, 30, 70, 70));
		reverbButton.states_([["", Color.black, Color(0.15, 0.15, 0.15)]]);
		reverbButton.action_({
			reverb1Window(this, on_top);
		});
		TextField(~gremMainWindow, Rect(180, 5, 70, 20)).string_("Reverb 1").background_(Color(0.325, 0.4, 0.5));
		reverb2Button = Button(~gremMainWindow, Rect(260, 30, 70, 70));
		reverb2Button.states = [["", Color.black, Color(0.15, 0.15, 0.15)]];
		reverb2Button.action_({
			reverb2Window(this, on_top);
		});
		TextField(~gremMainWindow, Rect(260, 5, 70, 20)).string_("Reverb 2").background_(Color(0.325, 0.4, 0.5));
		delayButton = Button(~gremMainWindow, Rect(340, 30, 70, 70));
		delayButton.states = [["", Color.black, Color(0.15, 0.15, 0.15)]];
		delayButton.action_({
			delayWindow(this, on_top);
		});
		TextField(~gremMainWindow, Rect(340, 5, 70, 20)).string_("Delay").background_(Color(0.325, 0.4, 0.5));
		filterButton = Button(~gremMainWindow, Rect(420, 30, 70, 70));
		filterButton.states = [["", Color.black, Color(0.15, 0.15, 0.15)]];
		filterButton.action_({
			filterWindow(this, on_top);
		});
		TextField(~gremMainWindow, Rect(420, 5, 70, 20)).string_("Filter").background_(Color(0.325, 0.4, 0.5));
		distortionButton = Button(~gremMainWindow, Rect(500, 30, 70, 70));
		distortionButton.states = [["", Color.black, Color(0.15, 0.15, 0.15)]];
		distortionButton.action_({
			distortionWindow(this, on_top);
		});
		TextField(~gremMainWindow, Rect(500, 5, 70, 20)).string_("Distortion").background_(Color(0.325, 0.4, 0.5));
	}

	*makeBuses {
		if(~gremMainBus.notNil){
			"buses already made".postln;
		};
		if(~gremMainBus.isNil){
			~gremMainBus = Bus.audio(Server.local, 2);
			~gremDrumBus = Bus.audio(Server.local, 2);
			~gremSynthBus = Bus.audio(Server.local, 2);
			~gremAltBus1 = Bus.audio(Server.local, 2);
			~gremAltBus2 = Bus.audio(Server.local, 2);
			~gremAltBus3 = Bus.audio(Server.local, 2);
			~gremLfo1Bus = Bus.control(Server.local, 1);
			~gremLfo2Bus = Bus.control(Server.local, 1);
			~gremLfo3Bus = Bus.control(Server.local, 1);
			~gremLfo4Bus = Bus.control(Server.local, 1);
			~gremLfo5Bus = Bus.control(Server.local, 1);
			~gremLfo6Bus = Bus.control(Server.local, 1);
			~gremLfo7Bus = Bus.control(Server.local, 1);
			~gremLfo8Bus = Bus.control(Server.local, 1);
			~gremLfo9Bus = Bus.control(Server.local, 1);
			~gremLfo10Bus = Bus.control(Server.local, 1);
			~gremReverbBus = Bus.audio(Server.local, 2);
			~gremReverb2Bus = Bus.audio(Server.local, 2);
			~gremDelayBus = Bus.audio(Server.local, 2);
			~gremFilterBus = Bus.audio(Server.local, 2);
			~gremDistortionBus = Bus.audio(Server.local, 2);
			~gremFmBus = Bus.audio(Server.local, 2);
			~gremModBus = Bus.audio(Server.local, 2);
			"buses made".postln;
		};




	}

	*mixerWindow {
		arg on_top = true;
		var volSpec, clipSpec, mainSlider, drumSlider, synthSlider, alt1Slider, alt2Slider, alt3Slider, clipperSlider, playButton;
		~gremMixerWindow = Window("Gremlin Mixer", Rect(50, 400, 270, 300)).front
		.alwaysOnTop_(on_top).
		background_(Color(0.62, 0, 0));
		volSpec = ControlSpec(0.001, 2.0, \exponential);
		clipSpec = ControlSpec(1.0, 0.01);
		mainSlider = Slider(~gremMixerWindow, Rect(20, 30, 20, 260)).valueAction_(0.5);
		drumSlider = Slider(~gremMixerWindow, Rect(50, 30, 20, 260)).valueAction_(0.5);
		synthSlider = Slider(~gremMixerWindow, Rect(80, 30, 20, 260)).valueAction_(0.5);
		alt1Slider = Slider(~gremMixerWindow, Rect(110, 30, 20, 260)).valueAction_(0.5);
		alt2Slider = Slider(~gremMixerWindow, Rect(140, 30, 20, 260)).valueAction_(0.5);
		alt3Slider = Slider(~gremMixerWindow, Rect(170, 30, 20, 260)).valueAction_(0.5);
		clipperSlider = Slider(~gremMixerWindow, Rect(200, 30, 20, 260)).valueAction_(0);
		playButton = Button(~gremMixerWindow, Rect(230, 30, 30, 30)).states_([["", Color.white, Color(0.15, 0.15, 0.15)]]);
		~mainSlider = mainSlider;
		~drumSlider = drumSlider;
		~synthSlider = synthSlider;
		~alt1Slider = alt1Slider;
		~alt2Slider = alt2Slider;
		~alt3Slider = alt3Slider;
		~clipSlider = clipperSlider;

		mainSlider.background_(Color(0.325, 0.4, 0.5));
		drumSlider.background_(Color(0.325, 0.4, 0.5));
		synthSlider.background_(Color(0.325, 0.4, 0.5));
		alt1Slider.background_(Color(0.325, 0.4, 0.5));
		alt2Slider.background_(Color(0.325, 0.4, 0.5));
		alt3Slider.background_(Color(0.325, 0.4, 0.5));
		clipperSlider.background_(Color(0.325, 0.4, 0.5));


		mainSlider.action_({ |v|
			Ndef(\gremMain).set(\mainMul, ~gremMainMul = volSpec.map(v.value));
			Ndef(\gremDrums).set(\drumsMainMul, ~gremMainMul = volSpec.map(v.value));
			Ndef(\gremSynths).set(\synthsMainMul, ~gremMainMul = volSpec.map(v.value));
			Ndef(\gremAlt1).set(\alt1MainMul, ~gremMainMul = volSpec.map(v.value));
			Ndef(\gremAlt2).set(\alt2MainMul, ~gremMainMul = volSpec.map(v.value));
			Ndef(\gremAlt3).set(\alt3MainMul, ~gremMainMul = volSpec.map(v.value));
			Ndef(\gremReverb).set(\greverb1Main, ~gremMainMul = volSpec.map(v.value));
			Ndef(\gremReverb2).set(\greverb2Main, ~gremMainMul = volSpec.map(v.value));
			Ndef(\gremDelay).set(\gdelayMain, ~gremMainMul = volSpec.map(v.value));
			Ndef(\gremFilter).set(\gfilterMain, ~gremMainMul = volSpec.map(v.value));
			Ndef(\gremDistortion).set(\gdistortionMain, ~gremMainMul = volSpec.map(v.value));

		});
		drumSlider.action_({ |v|
			Ndef(\gremDrums).set(\drumsMul, ~gremDrumsMul = volSpec.map(v.value));
		});
		synthSlider.action_({ |v|
			Ndef(\gremSynths).set(\synthsMul, ~gremSynthsMul = volSpec.map(v.value));
		});
		alt1Slider.action_({ |v|
			Ndef(\gremAlt1).set(\alt1Mul, ~gremAlt1Mul = volSpec.map(v.value));
		});
		alt2Slider.action_({ |v|
			Ndef(\gremAlt2).set(\alt2Mul, ~gremAlt2Mul = volSpec.map(v.value));
		});
		alt3Slider.action_({ |v|
			Ndef(\gremAlt3).set(\alt3Mul, ~gremAlt3Mul = volSpec.map(v.value));
		});
		clipperSlider.action_({ |v|
			Ndef(\gremMain).set(\clip, ~gremClip = clipSpec.map(v.value));
			Ndef(\gremDrums).set(\clip, ~gremClip = clipSpec.map(v.value));
			Ndef(\gremSynths).set(\clip, ~gremClip = clipSpec.map(v.value));
			Ndef(\gremAlt1).set(\clip, ~gremClip = clipSpec.map(v.value));
			Ndef(\gremAlt2).set(\clip, ~gremClip = clipSpec.map(v.value));
			Ndef(\gremAlt3).set(\clip, ~gremClip = clipSpec.map(v.value));
			Ndef(\gremReverb).set(\clip, ~gremClip = clipSpec.map(v.value));
			Ndef(\gremReverb2).set(\clip, ~gremClip = clipSpec.map(v.value));
			Ndef(\gremDelay).set(\clip, ~gremClip = clipSpec.map(v.value));
			Ndef(\gremFilter).set(\clip, ~gremClip = clipSpec.map(v.value));
			Ndef(\gremDistortion).set(\clip, ~gremClip = clipSpec.map(v.value));
		});

		mainSlider.valueAction_(0.5);
		drumSlider.valueAction_(0.5);
		synthSlider.valueAction_(0.5);
		alt1Slider.valueAction_(0.5);
		alt2Slider.valueAction_(0.5);
		alt3Slider.valueAction_(0.5);

		playButton.action_({
			if(~playSwitch.notNil){
				~playSwitch = ~playSwitch + 1;
				if(~playSwitch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playMixNodes;
				};
				if(~playSwitch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
					Ndef(\gremMain).free;
					Ndef(\gremDrums).free;
					Ndef(\gremSynths).free;
					Ndef(\gremAlt1).free;
					Ndef(\gremAlt2).free;
					Ndef(\gremAlt3).free;
				};
			};
			if(~playSwitch.isNil){
				~playSwitch = 0;
				if(~playSwitch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playMixNodes;
				};
				if(~playSwitch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
					Ndef(\gremMain).free;
					Ndef(\gremDrums).free;
					Ndef(\gremSynths).free;
					Ndef(\gremAlt1).free;
					Ndef(\gremAlt2).free;
					Ndef(\gremAlt3).free;
				};
			};

		});

		CmdPeriod.add({
			playButton.states_([["", Color.white, Color(0.15, 0.15, 0.15)]]);
			~playSwitch = nil;
		});
		TextField(~gremMixerWindow, Rect(20, 5, 30, 20)).string_("Main")
		.stringColor_(Color.white)
		.background_(Color(0.15, 0.15, 0.15));
		TextField(~gremMixerWindow, Rect(50, 5, 30, 20)).string_("Drum")
		.stringColor_(Color.white)
		.background_(Color(0.15, 0.15, 0.15));
		TextField(~gremMixerWindow, Rect(80, 5, 30, 20)).string_("Synth")
		.stringColor_(Color.white)
		.font_(Font(size: 9.25))
		.background_(Color(0.15, 0.15, 0.15));
		TextField(~gremMixerWindow, Rect(110, 5, 30, 20)).string_("Alt 1")
		.stringColor_(Color.white)
		.background_(Color(0.15, 0.15, 0.15));
		TextField(~gremMixerWindow, Rect(140, 5, 30, 20)).string_("Alt 2")
		.stringColor_(Color.white)
		.background_(Color(0.15, 0.15, 0.15));
		TextField(~gremMixerWindow, Rect(170, 5, 30, 20)).string_("Alt 3")
		.stringColor_(Color.white)
		.background_(Color(0.15, 0.15, 0.15));
		TextField(~gremMixerWindow, Rect(200, 5, 30, 20)).string_("Clip")
		.stringColor_(Color.white)
		.background_(Color(0.15, 0.15, 0.15));
		TextField(~gremMixerWindow, Rect(230, 5, 30, 20)).string_("Play")
		.stringColor_(Color.white)
		.background_(Color(0.15, 0.15, 0.15));
	}

	*playNodes{
		this.playMixNodes();
		this.playFx();
		this.playLfos();
	}

	*playFx {
		~gremFxGroup = Group(Server.local, 'addToTail');
		if(~gremReverbBus.notNil){
		Ndef(\gremReverb, {
			var in, mod;
			in = In.ar(~gremReverbBus, 2);
			mod = SinOsc.ar(\greverb1Freq.kr(1), 0, \greverb1Amp.kr(1));
			in = FreeVerb.ar(in, \greverb1Mix.kr(0.5), Clip.ar(\greverb1Room.kr(0.5) + (mod  * 0.1)), Clip.ar(\greverb1Damp.kr(0.5) + (mod * 0.1)));
			in = in * \greverb1Mul.kr(1);
			in = Limiter.ar(in, 0.5);
			in = in * \greverb1Main.kr(1);
			in = Clip.ar(in, \clip.kr(1).neg, \clip.kr);
			in = Clip.ar(in, -0.7, 0.7);
		}).play;
			Ndef(\gremReverb).group_(~gremFxGroup);
		};
		if(~gremReverb2Bus.notNil){
			Ndef(\gremReverb2, {
				var in, mod;
				in = In.ar(~gremReverb2Bus, 2);
				mod = SinOsc.ar(\greverb2Freq.kr(1), 0, \greverb2Amp.kr(1));
				in = FreeVerb.ar(in, Clip.ar(\greverb2Mix.kr(0.5) + (mod * 0.2)), Clip.ar(\greverb2Room.kr(0.5) + (mod * 0.2)), Clip.ar(\greverb2Damp.kr(0.5) + (mod * 0.2)));
				in = in * \greverb2Mul.kr(1) + (mod * 0.2);
				in = Limiter.ar(in, 0.5);
				in = in * \greverb2Main.kr(1);
			in = Clip.ar(in, \clip.kr(1).neg, \clip.kr);
			in = Clip.ar(in, -0.7, 0.7);
			}).play;
			Ndef(\gremReverb2).group_(~gremFxGroup);
		};
		if(~gremDelayBus.notNil){
			Ndef(\gremDelay, {
				var in, del;
				in = In.ar(~gremDelayBus, 2);
				del = DelayN.ar(in, \gdelayTime.kr(0.5), \gdelayTime.kr);
				in = in.blend(del, 0.75 * \gdelayMix.kr(1));
				del = DelayN.ar(in, \gdelayTime.kr(0.5), \gdelayTime.kr);
				in = in.blend(del, 0.5 * \gdelayMix.kr(1));
				del = DelayN.ar(in, \gdelayTime.kr(0.5), \gdelayTime.kr);
				in = in.blend(del, 0.35 * \gdelayMix.kr(1));
				del = DelayN.ar(in, \gdelayTime.kr(0.5), \gdelayTime.kr);
				in = in.blend(del, 0.15 * \gdelayMix.kr(1));
				in = in * \gdelayMul.kr(1);
				in = Limiter.ar(in, 0.5);
				in = in * \gdelayMain.kr(1);
			in = Clip.ar(in, \clip.kr(1).neg, \clip.kr);
			in = Clip.ar(in, -0.7, 0.7);
			}).play;
			Ndef(\gremDelay).group_(~gremFxGroup);
		};
		if(~gremFilterBus.notNil){
			Ndef(\gremFilter, {
				var in;
				in = In.ar(~gremFilterBus, 2);
				in = Select.ar(\gfilterSel.kr(0), [RLPF.ar(in, \gfilterFreq.kr(1000), \gfilterQ.kr(1)), BPF.ar(in, \gfilterFreq.kr, \gfilterQ.kr), RHPF.ar(in, \gfilterFreq.kr, \gfilterQ.kr)]);
				in = in * \gfilterMul.kr(1);
				in = Limiter.ar(in, 0.5);
				in = in * \gfilterMain.kr(1);
			in = Clip.ar(in, \clip.kr(1).neg, \clip.kr);
			in = Clip.ar(in, -0.7, 0.7);
			}).play;
			Ndef(\gremFilter).group_(~gremFxGroup);
		};
		if(~gremDistortionBus.notNil){
			Ndef(\gremDistortion, {
				var in;
				in = In.ar(~gremDistortionBus, 2);
				in = in.clip(\gdistortionDrive.kr(1));
				in = in * \gdistortionMul.kr(1);
				in = Limiter.ar(in, 0.5);
				in = in * \gdistortionMain.kr(1);
			in = Clip.ar(in, \clip.kr(1).neg, \clip.kr);
			in = Clip.ar(in, -0.7, 0.7);
			}).play;
			Ndef(\gremDistortion).group_(~gremFxGroup);
		};

		if(~gremReverbBus.isNil){
			"reverb 1 bus not made".postln;
		};
		if(~gremReverbBus.isNil){
			"reverb 2 bus not made".postln;
		};
		if(~gremDelayBus.isNil){
			"delay bus not made".postln;
		};
		if(~gremFilterBus.isNil){
			"filter bus not made".postln;
		};
		if(~gremDistortionBus.isNil){
			"distortion bus not made".postln;
		};
	}

	*playLfos {
		if(~gremLfo1Bus.notNil){
			Ndef(\gremLfo1, {
				var sig;
				sig = Select.kr(\sel1.kr(0), [SinOsc.ar(\freq1.kr(1), 0, \amp1.kr(1)),
					LFTri.kr(\freq1.kr, 0, \amp1.kr),
					LFSaw.kr(\freq1.kr, 0, \amp1.kr),
					LFPulse.kr(\freq1.kr, 0, 0.5, \amp1.kr) * 2 - \amp1.kr,
					LFNoise0.kr(\freq1.kr, \amp1.kr)]);
				Out.kr(~gremLfo1Bus, sig);
			});
			Ndef(\gremLfo1).play;
		};
		if(~gremLfo2Bus.notNil){
			Ndef(\gremLfo2, {
				var sig;
				sig = Select.kr(\sel2.kr(0), [SinOsc.ar(\freq2.kr(1), 0, \amp2.kr(1)),
					LFTri.kr(\freq2.kr, 0, \amp2.kr),
					LFSaw.kr(\freq2.kr, 0, \amp2.kr),
					LFPulse.kr(\freq2.kr, 0, 0.5, \amp2.kr) * 2 - \amp2.kr,
					LFNoise0.kr(\freq2.kr, \amp2.kr)]);
				Out.kr(~gremLfo2Bus, sig);
			});
			Ndef(\gremLfo2).play;
		};
		if(~gremLfo3Bus.notNil){
			Ndef(\gremLfo3, {
				var sig;
				sig = Select.kr(\sel3.kr(0), [SinOsc.ar(\freq3.kr(1), 0, \amp3.kr(1)),
					LFTri.kr(\freq3.kr, 0, \amp3.kr),
					LFSaw.kr(\freq3.kr, 0, \amp3.kr),
					LFPulse.kr(\freq3.kr, 0, 0.5, \amp3.kr) * 2 - \amp3.kr,
					LFNoise0.kr(\freq3.kr, \amp3.kr)]);
				Out.kr(~gremLfo3Bus, sig);
			});
			Ndef(\gremLfo3).play;

		};
		if(~gremLfo4Bus.notNil){
			Ndef(\gremLfo4, {
				var sig;
				sig = Select.kr(\sel4.kr(0), [SinOsc.ar(\freq4.kr(1), 0, \amp4.kr(1)),
					LFTri.kr(\freq4.kr, 0, \amp4.kr),
					LFSaw.kr(\freq4.kr, 0, \amp4.kr),
					LFPulse.kr(\freq4.kr, 0, 0.5, \amp4.kr) * 2 - \amp4.kr,
					LFNoise0.kr(\freq4.kr, \amp4.kr)]);
				Out.kr(~gremLfo4Bus, sig);
			});
			Ndef(\gremLfo4).play;

		};
		if(~gremLfo5Bus.notNil){
			Ndef(\gremLfo5, {
				var sig;
				sig = Select.kr(\sel5.kr(0), [SinOsc.ar(\freq5.kr(1), 0, \amp5.kr(1)),
					LFTri.kr(\freq5.kr, 0, \amp5.kr),
					LFSaw.kr(\freq5.kr, 0, \amp5.kr),
					LFPulse.kr(\freq5.kr, 0, 0.5, \amp5.kr) * 2 - \amp5.kr,
					LFNoise0.kr(\freq5.kr, \amp5.kr)]);
				Out.kr(~gremLfo5Bus, sig);
			});
			Ndef(\gremLfo5).play;

		};
		if(~gremLfo6Bus.notNil){
			Ndef(\gremLfo6, {
				var sig;
				sig = Select.kr(\sel6.kr(0), [SinOsc.ar(\freq6.kr(1), 0, \amp6.kr(1)),
					LFTri.kr(\freq6.kr, 0, \amp6.kr),
					LFSaw.kr(\freq6.kr, 0, \amp6.kr),
					LFPulse.kr(\freq6.kr, 0, 0.5, \amp6.kr) * 2 - \amp6.kr,
					LFNoise0.kr(\freq6.kr, \amp6.kr)]);
				Out.kr(~gremLfo6Bus, sig);
			});
			Ndef(\gremLfo6).play;

		};
		if(~gremLfo7Bus.notNil){
			Ndef(\gremLfo7, {
				var sig;
				sig = Select.kr(\sel7.kr(0), [SinOsc.ar(\freq7.kr(1), 0, \amp7.kr(1)),
					LFTri.kr(\freq7.kr, 0, \amp7.kr),
					LFSaw.kr(\freq7.kr, 0, \amp7.kr),
					LFPulse.kr(\freq7.kr, 0, 0.5, \amp7.kr) * 2 - \amp7.kr,
					LFNoise0.kr(\freq7.kr, \amp7.kr)]);
				Out.kr(~gremLfo7Bus, sig);
			});
			Ndef(\gremLfo7).play;

		};
		if(~gremLfo8Bus.notNil){
			Ndef(\gremLfo8, {
				var sig;
				sig = Select.kr(\sel8.kr(0), [SinOsc.ar(\freq8.kr(1), 0, \amp8.kr(1)),
					LFTri.kr(\freq8.kr, 0, \amp8.kr),
					LFSaw.kr(\freq8.kr, 0, \amp8.kr),
					LFPulse.kr(\freq8.kr, 0, 0.5, \amp8.kr) * 2 - \amp8.kr,
					LFNoise0.kr(\freq8.kr, \amp8.kr)]);
				Out.kr(~gremLfo8Bus, sig);
			});
			Ndef(\gremLfo8).play;

		};
		if(~gremLfo9Bus.notNil){
			Ndef(\gremLfo9, {
				var sig;
				sig = Select.kr(\sel9.kr(0), [SinOsc.ar(\freq9.kr(1), 0, \amp9.kr(1)),
					LFTri.kr(\fre9.kr, 0, \amp9.kr),
					LFSaw.kr(\freq9.kr, 0, \amp9.kr),
					LFPulse.kr(\freq9.kr, 0, 0.5, \amp9.kr) * 2 - \amp9.kr,
					LFNoise0.kr(\freq9.kr, \amp9.kr)]);
				Out.kr(~gremLfo9Bus, sig);
			});
			Ndef(\gremLfo9).play;

		};
		if(~gremLfo10Bus.notNil){
			Ndef(\gremLfo10, {
				var sig;
				sig = Select.kr(\sel10.kr(0), [SinOsc.ar(\freq10.kr(1), 0, \amp10.kr(1)),
					LFTri.kr(\freq10.kr, 0, \amp10.kr),
					LFSaw.kr(\freq10.kr, 0, \amp10.kr),
					LFPulse.kr(\freq10.kr, 0, 0.5, \amp10.kr)  * 2 - \amp10.kr,
					LFNoise0.kr(\freq10.kr, \amp10.kr)]);
				Out.kr(~gremLfo10Bus, sig);
			});
			Ndef(\gremLfo10).play;

		};
			if(~gremLfo1Bus.isNil){
			"lfo 1 bus not made".postln;
		};
		if(~gremLfo2Bus.isNil){
			"lfo 2 bus not made".postln;
		};
		if(~gremLfo3Bus.isNil){
			"lfo 3 bus not made".postln;
		};
		if(~gremLfo4Bus.isNil){
			"lfo 4 bus not made".postln;
		};
		if(~gremLfo5Bus.isNil){
			"lfo 5 bus not made".postln;
		};
		if(~gremLfo6Bus.isNil){
			"lfo 6 bus not made".postln;
		};
		if(~gremLfo7Bus.isNil){
			"lfo 7 bus not made".postln;
		};
		if(~gremLfo8Bus.isNil){
			"lfo 8 bus not made".postln;
		};
		if(~gremLfo9Bus.isNil){
			"lfo 9 bus not made".postln;
		};
		if(~gremLfo10Bus.isNil){
			"lfo 10 bus not made".postln;
		};
	}

	*playMixNodes{
		~gremMixGroup = Group(Server.local, 'addToTail');
		Group.free;
		~gremMixGroup = Group(Server.local, 'addToTail');

		if(~gremMainBus.notNil){
			Ndef(\gremMain, {
				var in;
				in = In.ar(~gremMainBus, 2);
				in = in * \mainMul.kr(1);
				in = Clip.ar(in, \clip.kr(1).neg, \clip.kr);
				in = Clip.ar(in, -0.7, 0.7);
				Out.ar(0, in);
			});
			Ndef(\gremMain).group_(~gremMixGroup);
			Ndef(\gremMain).play;
		};
		if(~gremDrumBus.notNil){
			Ndef(\gremDrums, {
				var in;
				in = In.ar(~gremDrumBus, 2);
				in = in * \drumsMul.kr(1);
				in = Limiter.ar(in, 0.5);
				in = in * \drumsMainMul.kr(1);
				in = Clip.ar(in, \clip.kr(1).neg, \clip.kr);
				in = Clip.ar(in, -0.7, 0.7);
			});
			Ndef(\gremDrums).group_(~gremMixGroup);
			Ndef(\gremDrums).play;

		};
		if(~gremSynthBus.notNil){
			Ndef(\gremSynths, {
				var in;
				in = In.ar(~gremSynthBus, 2);
				in = in * \synthsMul.kr(1);
				in = Clip.ar(in, -0.5, 0.5);
				in = in * \synthsMainMul.kr(1);
				in = Clip.ar(in, \clip.kr(1).neg, \clip.kr);
				in = Clip.ar(in, -0.7, 0.7);
			});
			Ndef(\gremSynths).group_(~gremMixGroup);
			Ndef(\gremSynths).play;
		};
		if(~gremAltBus1.notNil){
			Ndef(\gremAlt1, {
				var in;
				in = In.ar(~gremAltBus1, 2);
				in = in * \alt1Mul.kr(1);
				in = Limiter.ar(in, 0.5);
				in = in * \alt1MainMul.kr(1);
				in = Clip.ar(in, \clip.kr(1).neg, \clip.kr);
				in = Clip.ar(in, -0.7, 0.7);
			});
			Ndef(\gremAlt1).group_(~gremMixGroup);
			Ndef(\gremAlt1).play;
		};
		if(~gremAltBus2.notNil){
			Ndef(\gremAlt2, {
				var in;
				in = In.ar(~gremAltBus2, 2);
				in = in * \alt2Mul.kr(1);
				in = Limiter.ar(in, 0.5);
				in = in * \alt2MainMul.kr(1);
				in = Clip.ar(in, \clip.kr(1).neg, \clip.kr);
				in = Clip.ar(in, -0.7, 0.7);
			});
			Ndef(\gremAlt2).group_(~gremMixGroup);
			Ndef(\gremAlt2).play;
		};
		if(~gremAltBus3.notNil){
			Ndef(\gremAlt3, {
				var in;
				in = In.ar(~gremAltBus3, 2);
				in = in * \alt3Mul.kr(1);
				in = Limiter.ar(in, 0.5);
				in = in * \alt3MainMul.kr(1);
				in = Clip.ar(in, \clip.kr(1).neg, \clip.kr);
				in = Clip.ar(in, -0.7, 0.7);
			});
			Ndef(\gremAlt3).group_(~gremMixGroup);
			Ndef(\gremAlt3).play;
		};
		if(~gremMainBus.isNil){
			"main bus not made".postln;
		};
		if(~gremDrumBus.isNil){
			"drum bus not made".postln;
		};
		if(~gremSynthBus.isNil){
			"synth bus not made".postln;
		};
		if(~gremAltBus1.isNil){
			"alt 1 bus not made".postln;
		};
		if(~gremAltBus2.isNil){
			"alt 2 bus not made".postln;
		};
		if(~gremAltBus3.isNil){
			"alt 3 bus not made".postln;
		};
	}

	*lfoWindow{
		arg on_top = true;
		var freqSpec, ampSpec, lfo1Slider, lfo2Slider, lfo3Slider, lfo4Slider, lfo5Slider, lfo6Slider, lfo7Slider,
		lfo8Slider, lfo9Slider, lfo10Slider, lfo1Knob, lfo2Knob, lfo3Knob, lfo4Knob, lfo5Knob, lfo6Knob, lfo7Knob,
		lfo8Knob, lfo9Knob, lfo10Knob, dropDown1, dropDown2, dropDown3, dropDown4, dropDown5,
		dropDown6, dropDown7, dropDown8, dropDown9, dropDown10, playButton, mapButton;
		~gremLfoWindow = Window("Gremlin LFO's", Rect(0, 70, 480, 300)).background_(Color(0.62, 0, 0))
		.front
		.alwaysOnTop_(on_top);
		ampSpec = ControlSpec(0.01, 3.0, \exponential);
		freqSpec = ControlSpec(0.01, 50.0, \exponential);
		lfo1Slider = Slider(~gremLfoWindow, Rect(10, 20, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo1Knob = Knob(~gremLfoWindow, Rect(30, 55, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo2Slider = Slider(~gremLfoWindow, Rect(90, 20, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo2Knob = Knob(~gremLfoWindow, Rect(110, 55, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo3Slider = Slider(~gremLfoWindow, Rect(170, 20, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo3Knob = Knob(~gremLfoWindow, Rect(190, 55, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo4Slider = Slider(~gremLfoWindow, Rect(250, 20, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo4Knob = Knob(~gremLfoWindow, Rect(270, 55, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo5Slider = Slider(~gremLfoWindow, Rect(330, 20, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo5Knob = Knob(~gremLfoWindow, Rect(350, 55, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo6Slider = Slider(~gremLfoWindow, Rect(10, 160, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo6Knob = Knob(~gremLfoWindow, Rect(30, 195, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo7Slider = Slider(~gremLfoWindow, Rect(90, 160, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo7Knob = Knob(~gremLfoWindow, Rect(110, 195, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo8Slider = Slider(~gremLfoWindow, Rect(170, 160, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo8Knob = Knob(~gremLfoWindow, Rect(190, 195, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo9Slider = Slider(~gremLfoWindow, Rect(250, 160, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo9Knob = Knob(~gremLfoWindow, Rect(270, 195, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		lfo10Slider = Slider(~gremLfoWindow, Rect(330, 160, 10, 120)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.5);
		lfo10Knob = Knob(~gremLfoWindow, Rect(350, 195, 50, 50)).background_(Color(0.15, 0.15, 0.15))
		.valueAction_(0.25);
		~lfo1Slider = lfo1Slider;
		~lfo2Slider = lfo2Slider;
		~lfo3Slider = lfo3Slider;
		~lfo4Slider = lfo4Slider;
		~lfo5Slider = lfo5Slider;
		~lfo6Slider = lfo6Slider;
		~lfo7Slider = lfo7Slider;
		~lfo8Slider = lfo8Slider;
		~lfo9Slider = lfo9Slider;
		~lfo10Slider = lfo10Slider;
		~lfo1Knob = lfo1Knob;
		~lfo2Knob = lfo2Knob;
		~lfo3Knob = lfo3Knob;
		~lfo4Knob = lfo4Knob;
		~lfo5Knob = lfo5Knob;
		~lfo6Knob = lfo6Knob;
		~lfo7Knob = lfo7Knob;
		~lfo8Knob = lfo8Knob;
		~lfo9Knob = lfo9Knob;
		~lfo10Knob = lfo10Knob;
		dropDown1 = PopUpMenu(~gremLfoWindow, Rect(30, 110, 50, 20));
		dropDown2 = PopUpMenu(~gremLfoWindow, Rect(110, 110, 50, 20));
		dropDown3 = PopUpMenu(~gremLfoWindow, Rect(190, 110, 50, 20));
		dropDown4 = PopUpMenu(~gremLfoWindow, Rect(270, 110, 50, 20));
		dropDown5 = PopUpMenu(~gremLfoWindow, Rect(350, 110, 50, 20));
		dropDown6 = PopUpMenu(~gremLfoWindow, Rect(30, 250, 50, 20));
		dropDown7 = PopUpMenu(~gremLfoWindow, Rect(110, 250, 50, 20));
		dropDown8 = PopUpMenu(~gremLfoWindow, Rect(190, 250, 50, 20));
		dropDown9 = PopUpMenu(~gremLfoWindow, Rect(270, 250, 50, 20));
		dropDown10 = PopUpMenu(~gremLfoWindow, Rect(350, 250, 50, 20));
		playButton = Button(~gremLfoWindow,Rect(420, 50, 50, 50)).states_([["", Color.black, Color(0.15, 0.15, 0.15)]]);
		mapButton = Button(~gremLfoWindow,Rect(420, 145, 50, 50)).states_([["", Color.black, Color(0.15, 0.15, 0.15)]]);
		dropDown1.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown2.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown3.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown4.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown5.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown6.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown7.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown8.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown9.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		dropDown10.items = ["Sine", "Tri", "Saw", "Square", "Rand"];
		TextField(~gremLfoWindow, Rect(30, 25, 50, 20)).string_("LFO 1");
		TextField(~gremLfoWindow, Rect(110, 25, 50, 20)).string_("LFO 2");
		TextField(~gremLfoWindow, Rect(190, 25, 50, 20)).string_("LFO 3");
		TextField(~gremLfoWindow, Rect(270, 25, 50, 20)).string_("LFO 4");
		TextField(~gremLfoWindow, Rect(350, 25, 50, 20)).string_("LFO 5");
		TextField(~gremLfoWindow, Rect(420, 25, 50, 20)).string_("Play");
		TextField(~gremLfoWindow, Rect(30, 165, 50, 20)).string_("LFO 6");
		TextField(~gremLfoWindow, Rect(110, 165, 50, 20)).string_("LFO 7");
		TextField(~gremLfoWindow, Rect(190, 165, 50, 20)).string_("LFO 8");
		TextField(~gremLfoWindow, Rect(270, 165, 50, 20)).string_("LFO 9");
		TextField(~gremLfoWindow, Rect(350, 165, 50, 20)).string_("LFO 10");
		TextField(~gremLfoWindow, Rect(420, 115, 30, 20)).string_("Map");

		lfo1Slider.action_({ |v|
			Ndef(\gremLfo1).set(\amp1, ampSpec.map(v.value));
		});
		lfo1Knob.action_({ |v|
			Ndef(\gremLfo1).set(\freq1, freqSpec.map(v.value));
		});
		lfo2Slider.action_({ |v|
			Ndef(\gremLfo2).set(\amp2, ampSpec.map(v.value));
		});
		lfo2Knob.action_({ |v|
			Ndef(\gremLfo2).set(\freq2, freqSpec.map(v.value));
		});
		lfo3Slider.action_({ |v|
			Ndef(\gremLfo3).set(\amp3, ampSpec.map(v.value));
		});
		lfo3Knob.action_({ |v|
			Ndef(\gremLfo3).set(\freq3, freqSpec.map(v.value));
		});
		lfo4Slider.action_({ |v|
			Ndef(\gremLfo4).set(\amp4, ampSpec.map(v.value));
		});
		lfo4Knob.action_({ |v|
			Ndef(\gremLfo4).set(\freq4, freqSpec.map(v.value));
		});
		lfo5Slider.action_({ |v|
			Ndef(\gremLfo5).set(\amp5, ampSpec.map(v.value));
		});
		lfo5Knob.action_({ |v|
			Ndef(\gremLfo5).set(\freq5, freqSpec.map(v.value));
		});
		lfo6Slider.action_({ |v|
			Ndef(\gremLfo6).set(\amp6, ampSpec.map(v.value));
		});
		lfo6Knob.action_({ |v|
			Ndef(\gremLfo6).set(\freq6, freqSpec.map(v.value));
		});
		lfo7Slider.action_({ |v|
			Ndef(\gremLfo7).set(\amp7, ampSpec.map(v.value));
		});
		lfo7Knob.action_({ |v|
			Ndef(\gremLfo7).set(\freq7, freqSpec.map(v.value));
		});
		lfo8Slider.action_({ |v|
			Ndef(\gremLfo8).set(\amp8, ampSpec.map(v.value));
		});
		lfo8Knob.action_({ |v|
			Ndef(\gremLfo8).set(\freq8, freqSpec.map(v.value));
		});
		lfo9Slider.action_({ |v|
			Ndef(\gremLfo9).set(\amp9, ampSpec.map(v.value));
		});
		lfo9Knob.action_({ |v|
			Ndef(\gremLfo9).set(\freq9, freqSpec.map(v.value));
		});
		lfo10Slider.action_({ |v|
			Ndef(\gremLfo10).set(\amp10, ampSpec.map(v.value));
		});
		lfo10Knob.action_({ |v|
			Ndef(\gremLfo10).set(\freq10, freqSpec.map(v.value));
		});

		lfo1Slider.valueAction_(0.5);
		lfo2Slider.valueAction_(0.5);
		lfo3Slider.valueAction_(0.5);
		lfo4Slider.valueAction_(0.5);
		lfo5Slider.valueAction_(0.5);
		lfo6Slider.valueAction_(0.5);
		lfo7Slider.valueAction_(0.5);
		lfo8Slider.valueAction_(0.5);
		lfo9Slider.valueAction_(0.5);
		lfo10Slider.valueAction_(0.5);
		lfo1Knob.valueAction_(0.5);
		lfo2Knob.valueAction_(0.5);
		lfo3Knob.valueAction_(0.5);
		lfo4Knob.valueAction_(0.5);
		lfo5Knob.valueAction_(0.5);
		lfo6Knob.valueAction_(0.5);
		lfo7Knob.valueAction_(0.5);
		lfo8Knob.valueAction_(0.5);
		lfo9Knob.valueAction_(0.5);
		lfo10Knob.valueAction_(0.5);

		mapButton.action_({
			mapWindow(this, on_top);
		});

			playButton.action_({
			if(~playLSwitch.notNil){
				~playLSwitch = ~playLSwitch + 1;
				if(~playLSwitch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playLfos;
				};
				if(~playLSwitch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
						Ndef(\gremLfo1).free;
						Ndef(\gremLfo2).free;
						Ndef(\gremLfo3).free;
						Ndef(\gremLfo4).free;
						Ndef(\gremLfo5).free;
						Ndef(\gremLfo6).free;
						Ndef(\gremLfo7).free;
						Ndef(\gremLfo8).free;
						Ndef(\gremLfo9).free;
						Ndef(\gremLfo10).free;
				};
				};
			if(~playLSwitch.isNil){
				~playLSwitch = 0;
				if(~playLSwitch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playLfos;
				};
				if(~playLSwitch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
						Ndef(\gremLfo1).free;
						Ndef(\gremLfo2).free;
						Ndef(\gremLfo3).free;
						Ndef(\gremLfo4).free;
						Ndef(\gremLfo5).free;
						Ndef(\gremLfo6).free;
						Ndef(\gremLfo7).free;
						Ndef(\gremLfo8).free;
						Ndef(\gremLfo9).free;
						Ndef(\gremLfo10).free;
				};
			};

		});

		dropDown1.action_({|v|
			Ndef(\gremLfo1).set(\sel1, v.value);
		});
		dropDown2.action_({|v|
			Ndef(\gremLfo2).set(\sel2, v.value);
		});
		dropDown3.action_({|v|
			Ndef(\gremLfo3).set(\sel3, v.value);
		});
		dropDown4.action_({|v|
			Ndef(\gremLfo4).set(\sel4, v.value);
		});
		dropDown5.action_({|v|
			Ndef(\gremLfo5).set(\sel5, v.value);
		});
		dropDown6.action_({|v|
			Ndef(\gremLfo6).set(\sel6, v.value);
		});
		dropDown7.action_({|v|
			Ndef(\gremLfo7).set(\sel7, v.value);
		});
		dropDown8.action_({|v|
			Ndef(\gremLfo8).set(\sel8, v.value);
		});
		dropDown9.action_({|v|
			Ndef(\gremLfo9).set(\sel9, v.value);
		});
		dropDown10.action_({|v|
			Ndef(\gremLfo10).set(\sel10, v.value);
		});

		CmdPeriod.add({
			playButton.states_([["", Color.white, Color(0.15, 0.15, 0.15)]]);
			~playLSwitch = nil;
		});

	}

	*reverb1Window {
		arg on_top = true;
		var playButton, mixSpec, volSpec, mulSlider, freqSpec, mixSlider, roomSlider, dampSlider, ampSlider, freqKnob;
		mixSpec = ControlSpec();
		volSpec = ControlSpec(0.001, 2.0, \exponential);
		freqSpec = ControlSpec(0.01, 30.0, \exponential);
		~gremReverb1Window = Window(
			"Reverb 1", Rect(480, 70, 320, 300)).front.
		background_(Color(0.62, 0, 0)).
		alwaysOnTop_(on_top);
		mulSlider = Slider(~gremReverb1Window, Rect(20, 30, 20, 260)).
		background_(Color(0.325, 0.4, 0.5)).
		valueAction_(0.5);
		mixSlider = Slider(~gremReverb1Window, Rect(50, 30, 20, 260)).
		background_(Color(0.325, 0.4, 0.5)).
		valueAction_(0.5);
		roomSlider = Slider(~gremReverb1Window, Rect(80, 30, 20, 260)).
		background_(Color(0.325, 0.4, 0.5)).
		valueAction_(0.5);
		dampSlider = Slider(~gremReverb1Window, Rect(110, 30, 20, 260)).
		background_(Color(0.325, 0.4, 0.5)).
		valueAction_(0.5);
		ampSlider = Slider(~gremReverb1Window, Rect(140, 30, 20, 260)).
		background_(Color(0.325, 0.4, 0.5)).
		valueAction_(0.5);
		freqKnob = Knob(~gremReverb1Window, Rect(190, 150, 100, 100)).
		background_(Color(0.325, 0.4, 0.5));
		playButton = Button(~gremReverb1Window, Rect(170, 30, 50, 50)).
		states_([["", Color(0.15, 0.15, 0.15), Color(0.15, 0.15, 0.15)]]);
		~r1MulSlider = mulSlider;
		~r1MixSlider = mixSlider;
		~r1RoomSlider = roomSlider;
		~r1DampSlider = dampSlider;
		~r1AmpSlider = ampSlider;
		~r1FreqKnob = freqKnob;

		mulSlider.action_({|v|
			Ndef(\gremReverb).set(\greverb1Mul, ~greverbMul = volSpec.map(v.value));
		});
		mixSlider.action_({|v|
			Ndef(\gremReverb).set(\greverb1Mix, ~greverbMix = mixSpec.map(v.value));
		});

		roomSlider.action_({|v|
			Ndef(\gremReverb).set(\greverb1Room, ~greverbRoom = mixSpec.map(v.value));
		});

		dampSlider.action_({|v|
			Ndef(\gremReverb).set(\greverb1Damp, ~greverbDamp = mixSpec.map(v.value));
		});

		ampSlider.action_({|v|
			Ndef(\gremReverb).set(\greverb1Amp, ~greverbAmp = mixSpec.map(v.value));
		});

		freqKnob.action_({|v|
			Ndef(\gremReverb).set(\greverb1Freq, ~greverbFreq = mixSpec.map(v.value));
		});

		mulSlider.valueAction_(0.5);
		mixSlider.valueAction_(0.5);
		roomSlider.valueAction_(0.5);
		dampSlider.valueAction_(0.5);
		ampSlider.valueAction_(0.5);
		freqKnob.valueAction_(0.5);


		TextField(~gremReverb1Window, Rect(20, 5, 29, 20)).string_("Vol");
		TextField(~gremReverb1Window, Rect(50, 5, 29, 20)).string_("Mix");
		TextField(~gremReverb1Window, Rect(80, 5, 29, 20)).string_("Room").font_(Font(size: 9.5));
		TextField(~gremReverb1Window, Rect(110, 5, 29, 20)).string_("Damp").font_(Font(size: 9.5));
		TextField(~gremReverb1Window, Rect(140, 5, 29, 20)).string_("Mod");
		TextField(~gremReverb1Window, Rect(170, 5, 35, 20)).string_("Play");
		TextField(~gremReverb1Window, Rect(170, 110, 70, 20)).string_("Mod freq");

		playButton.action_({
			if(~playR1Switch.notNil){
				~playR1Switch = ~playR1Switch + 1;
				if(~playR1Switch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playFx;
				};
				if(~playR1Switch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
					Ndef(\gremReverb).free;
				};
			};
			if(~playR1Switch.isNil){
				~playR1Switch = 0;
				if(~playR1Switch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playFx;
				};
				if(~playR1Switch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
					Ndef(\gremReverb).free;
				};
			};

		});

		CmdPeriod.add({
			playButton.states_([["", Color.white, Color(0.15, 0.15, 0.15)]]);
			~playR1Switch = nil;
		});

	}

	*reverb2Window{
		arg on_top = true;
		var playButton, mixSpec, volSpec, mulSlider, freqSpec, mixSlider, roomSlider, dampSlider, ampSlider, freqKnob;
		mixSpec = ControlSpec();
		volSpec = ControlSpec(0.001, 2.0, \exponential);
		freqSpec = ControlSpec(0.01, 30.0, \exponential);
		~gremReverb2Window = Window(
			"Reverb 2", Rect(800, 70, 320, 300)).front.
		background_(Color(0.62, 0, 0)).
		alwaysOnTop_(on_top);
		mulSlider = Slider(~gremReverb2Window, Rect(20, 30, 20, 260)).
		background_(Color(0.325, 0.4, 0.5)).
		valueAction_(0.5);
		mixSlider = Slider(~gremReverb2Window, Rect(50, 30, 20, 260)).
		background_(Color(0.325, 0.4, 0.5)).
		valueAction_(0.5);
		roomSlider = Slider(~gremReverb2Window, Rect(80, 30, 20, 260)).
		background_(Color(0.325, 0.4, 0.5)).
		valueAction_(0.5);
		dampSlider = Slider(~gremReverb2Window, Rect(110, 30, 20, 260)).
		background_(Color(0.325, 0.4, 0.5)).
		valueAction_(0.5);
		ampSlider = Slider(~gremReverb2Window, Rect(140, 30, 20, 260)).
		background_(Color(0.325, 0.4, 0.5)).
		valueAction_(0.5);
		freqKnob = Knob(~gremReverb2Window, Rect(190, 150, 100, 100)).
		background_(Color(0.325, 0.4, 0.5));
		playButton = Button(~gremReverb2Window, Rect(170, 30, 50, 50)).
		states_([["", Color(0.15, 0.15, 0.15), Color(0.15, 0.15, 0.15)]]);
		~r2MulSlider = mulSlider;
		~r2MixSlider = mixSlider;
		~r2RoomSlider = roomSlider;
		~r2DampSlider = dampSlider;
		~r2AmpSlider = ampSlider;
		~r2FreqKnob = freqKnob;

		mulSlider.action_({|v|
			Ndef(\gremReverb2).set(\greverb2Mul, ~greverb2Mul = volSpec.map(v.value));
		});

		mixSlider.action_({|v|
			Ndef(\gremReverb2).set(\greverb2Mix, ~greverb2Mix = mixSpec.map(v.value));
		});

		roomSlider.action_({|v|
			Ndef(\gremReverb2).set(\greverb2Room, ~greverb2Room = mixSpec.map(v.value));
		});

		dampSlider.action_({|v|
			Ndef(\gremReverb2).set(\greverb2Damp, ~greverb2Damp = mixSpec.map(v.value));
		});

		ampSlider.action_({|v|
			Ndef(\gremReverb2).set(\greverb2Amp, ~greverb2Amp = mixSpec.map(v.value));
		});

		freqKnob.action_({|v|
			Ndef(\gremReverb2).set(\greverb2Freq, ~greverb2Freq = mixSpec.map(v.value));
		});


		mulSlider.valueAction_(0.5);
		mixSlider.valueAction_(0.5);
		roomSlider.valueAction_(0.5);
		dampSlider.valueAction_(0.5);
		ampSlider.valueAction_(0.5);
		freqKnob.valueAction_(0.5);


		TextField(~gremReverb2Window, Rect(20, 5, 29, 20)).string_("Vol");
		TextField(~gremReverb2Window, Rect(50, 5, 29, 20)).string_("Mix");
		TextField(~gremReverb2Window, Rect(80, 5, 29, 20)).string_("Room").font_(Font(size: 9.5));
		TextField(~gremReverb2Window, Rect(110, 5, 29, 20)).string_("Damp").font_(Font(size: 9.5));
		TextField(~gremReverb2Window, Rect(140, 5, 29, 20)).string_("Mod");
		TextField(~gremReverb2Window, Rect(170, 5, 35, 20)).string_("Play");
		TextField(~gremReverb2Window, Rect(170, 110, 70, 20)).string_("Mod freq");

		playButton.action_({
			if(~playR2Switch.notNil){
				~playR2Switch = ~playR2Switch + 1;
				if(~playR2Switch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playFx;
				};
				if(~playR2Switch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
					Ndef(\gremReverb).free;
				};
			};
			if(~playR2Switch.isNil){
				~playR2Switch = 0;
				if(~playR2Switch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playFx;
				};
				if(~playR2Switch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
					Ndef(\gremReverb2).free;
				};
			};

		});

		CmdPeriod.add({
			playButton.states_([["", Color.white, Color(0.15, 0.15, 0.15)]]);
			~playR2Switch = nil;
		});

	}


	*delayWindow {
		arg on_top = true;
		var mulSlider, mixSlider, timeKnob, timeSpec, mixSpec, mulSpec, playButton;
		~gremDelayWindow = Window(
			"Delay", Rect(1120, 70, 240, 300)).front.
		background_(Color(0.62, 0, 0)).
		alwaysOnTop_(on_top);
		mulSlider = Slider(~gremDelayWindow, Rect(10, 30, 20, 260));
		mixSlider = Slider(~gremDelayWindow, Rect(40, 30, 20, 260));
		timeKnob = Knob(~gremDelayWindow, Rect(100, 150, 100, 100));
		playButton = Button(~gremDelayWindow, Rect(100, 30, 50, 50));
		TextField(~gremDelayWindow, Rect(10, 5, 30, 20)).string_("Vol");
		TextField(~gremDelayWindow, Rect(40, 5, 30, 20)).string_("Mix");
		TextField(~gremDelayWindow, Rect(100, 5, 30, 20)).string_("Play");
		TextField(~gremDelayWindow, Rect(100, 115, 30, 20)).string_("Time");
		mulSlider.background_(Color(0.15, 0.15, 0.15));
		mixSlider.background_(Color(0.15, 0.15, 0.15));
		timeKnob.background_(Color(0.15, 0.15, 0.15));
		playButton.states_([["", Color.black, Color(0.15, 0.15, 0.15)]]);

		~dMulSlider = mulSlider;
		~dMixSlider = mixSlider;
		~dTimeKnob = timeKnob;

		timeSpec = ControlSpec(0.1, 3);
		mixSpec = ControlSpec();
		mulSpec = ControlSpec(0.001, 2.0);

		timeKnob.action_({|v|
			Ndef(\gremDelay).set(\gdelayTime, ~gremDelayTime = timeSpec.map(v.value));
		});

		mixSlider.action_({|v|
			Ndef(\gremDelay).set(\gdelayMix, ~gremDelayMix = mixSpec.map(v.value));
		});

		mulSlider.action_({|v|
			Ndef(\gremDelay).set(\gdelayMul,  ~gremDelayMul = mulSpec.map(v.value));
		});

		mulSlider.valueAction_(0.5);
		mixSlider.valueAction_(0.5);
		timeKnob.valueAction_(0.5);

		playButton.action_({
			if(~playDSwitch.notNil){
				~playDSwitch = ~playDSwitch + 1;
				if(~playDSwitch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playFx;
				};
				if(~playDSwitch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
					Ndef(\gremDelay).free;
				};
			};
			if(~playDSwitch.isNil){
				~playDSwitch = 0;
				if(~playDSwitch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playFx;
				};
				if(~playDSwitch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
					Ndef(\gremDelay).free;
				};
			};

		});

		CmdPeriod.add({
			playButton.states_([["", Color.white, Color(0.15, 0.15, 0.15)]]);
			~playDSwitch = nil;
		});


	}

	*filterWindow {
		arg on_top = true;
		var playButton, freqKnob, resSlider, mulSlider, volSpec, resSpec, freqSpec, dropDown;
		freqSpec = ControlSpec(30.0, 20000, \exponential);
		resSpec = ControlSpec(1, 0);
		volSpec = ControlSpec(0.001, 2.0, \exponential);
		~gremFilterWindow = Window(
			"Filter", Rect(320, 400, 240, 300)).front.
		background_(Color(0.62, 0, 0)).
		alwaysOnTop_(on_top);
		mulSlider = Slider(~gremFilterWindow, Rect(10, 30, 20, 260));
		resSlider = Slider(~gremFilterWindow, Rect(50, 30, 20, 260));
		playButton = Button(~gremFilterWindow, Rect(170, 30, 50, 50));
		freqKnob = Knob(~gremFilterWindow, Rect(110, 140, 100, 100));
		dropDown = PopUpMenu(~gremFilterWindow, Rect(110, 30, 50, 15)).items_(["Low", "Band", "High"]);
		TextField(~gremFilterWindow, Rect(10, 5, 30, 15)).string_("Vol");
		TextField(~gremFilterWindow, Rect(50, 5, 30, 15)).string_("Res");
		TextField(~gremFilterWindow, Rect(170, 5, 40, 15)).string_("Play");
		TextField(~gremFilterWindow, Rect(110, 115, 30, 15)).string_("Freq");
		TextField(~gremFilterWindow, Rect(110, 5, 50, 15)).string_("Type");

		~fMulSlider = mulSlider;
		~fResSlider = resSlider;
		~fFreqKnob = freqKnob;
		~fTypeDropDown = dropDown;


		mulSlider.background_(Color(0.325, 0.4, 0.5));
		resSlider.background_(Color(0.325, 0.4, 0.5));
		playButton.states_([["", Color.black, Color(0.325, 0.4, 0.5)]]);
		freqKnob.background_(Color(0.325, 0.4, 0.5));

		mulSlider.action_({|v|
			Ndef(\gremFilter).set(\gfilterMul, volSpec.map(v.value));
		});
		resSlider.action_({|v|
			Ndef(\gremFilter).set(\gfilterQ, resSpec.map(v.value));
		});
		freqKnob.action_({|v|
			Ndef(\gremFilter).set(\gfilterFreq, freqSpec.map(v.value));
		});
		dropDown.action_({|v|
			Ndef(\gremFilter).set(\gfilterSel, v.value);
		});

		mulSlider.valueAction_(0.5);
		resSlider.valueAction_(0.5);
		freqKnob.valueAction_(0.5);

		playButton.action_({
			if(~playFSwitch.notNil){
				~playFSwitch = ~playFSwitch + 1;
				if(~playFSwitch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playFx;
				};
				if(~playFSwitch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
					Ndef(\gremDelay).free;
				};
			};
			if(~playFSwitch.isNil){
				~playFSwitch = 0;
				if(~playFSwitch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playFx;
				};
				if(~playFSwitch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
					Ndef(\gremDelay).free;
				};
			};

		});

		CmdPeriod.add({
			playButton.states_([["", Color.white, Color(0.15, 0.15, 0.15)]]);
			~playFSwitch = nil;
		});

	}


	*distortionWindow {
		arg on_top = true;
		var playButton, mulSlider, driveKnob, mixSpec, mulSpec;
		~gremDistortionWindow = Window(
			"Distortion", Rect(800, 550, 250, 170)).front.
		background_(Color(0.62, 0, 0)).
		alwaysOnTop_(on_top);
		mixSpec = ControlSpec(0, 0.4);
		mulSpec = ControlSpec(0.01, 2.0, \exponential);
		mulSlider = Slider(~gremDistortionWindow, Rect(10, 30, 20, 130)).
		background_(Color(0.15, 0.15, 0.15));
		driveKnob = Knob(~gremDistortionWindow, Rect(60, 65, 90, 90)).
		background_(Color(0.15, 0.15, 0.15));
		playButton = Button(~gremDistortionWindow, Rect(160, 30, 50, 50)).
		states_([["", Color.rand, Color(0.15, 0.15, 0.15)]]);
		TextField(~gremDistortionWindow, Rect(10, 5, 30, 15)).string_("Vol");
		TextField(~gremDistortionWindow, Rect(60, 5, 40, 15)).string_("Drive");
		TextField(~gremDistortionWindow, Rect(160, 5, 40, 15)).string_("Play");

		~diMulSlider = mulSlider;
		~diDriveKnob = driveKnob;

		driveKnob.action_({|v|
			Ndef(\gremDistortion).set(\gdistortionDrive, mixSpec.map(v.value));
		});

		mulSlider.action_({|v|
			Ndef(\gremDistortion).set(\gdistortionMul, mulSpec.map(v.value));
		});

		playButton.action_({
			if(~playDiSwitch.notNil){
				~playDiSwitch = ~playDiSwitch + 1;
				if(~playDiSwitch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playFx;
				};
				if(~playDiSwitch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
					Ndef(\gremDelay).free;
				};
			};
			if(~playDiSwitch.isNil){
				~playDiSwitch = 0;
				if(~playDiSwitch % 2 == 0){
					playButton.states = [["", Color.black, Color.green]];
					this.makeBuses;
					this.playFx;
				};
				if(~playDiSwitch % 2 != 0){
					playButton.states = [["", Color.black, Color.red]];
					Ndef(\gremDelay).free;
				};
			};

		});

		CmdPeriod.add({
			playButton.states_([["", Color.white, Color(0.15, 0.15, 0.15)]]);
			~playDiSwitch = nil;
		});

		driveKnob.valueAction_(0.5);
		mulSlider.valueAction_(0.5);


	}

	*mapWindow {
		arg on_top = true;
		var lfo1Button, lfo2Button,  lfo3Button,  lfo4Button,  lfo5Button,  lfo6Button,  lfo7Button,  lfo8Button,
		 lfo9Button,  lfo10Button, r1VolButton, r1MixButton, r1RoomButton, r1DampButton, r1ModButton, r1FreqButton, r2VolButton, r2MixButton, r2RoomButton, r2DampButton, r2ModButton, r2FreqButton, dVolButton, dMixButton, dTimeButton, fVolButton, fResButton, fFreqButton, diVolButton, diDriveButton,  mainButton, drumButton, synthButton, alt1Button, alt2Button, alt3Button, clipButton, lfo1Amp, lfo2Amp, lfo3Amp, lfo4Amp, lfo5Amp, lfo6Amp, lfo7Amp, lfo8Amp, lfo9Amp, lfo10Amp, lfo1Freq, lfo2Freq, lfo3Freq, lfo4Freq, lfo5Freq, lfo6Freq, lfo7Freq, lfo8Freq, lfo9Freq, lfo10Freq;
		~gremMapWindow = Window("Map LFO's", Rect(100, 40, 765, 640)).front.
		background_(Color(0.62, 0, 0)).
		alwaysOnTop_(on_top);
		TextField(~gremMapWindow, Rect(10, 5, 45, 15)).string_("LFO's");
		TextField(~gremMapWindow, Rect(10, 25, 40, 15)).string_("LFO1");
		TextField(~gremMapWindow, Rect(60, 25, 40, 15)).string_("LFO2");
		TextField(~gremMapWindow, Rect(110, 25, 40, 15)).string_("LFO3");
		TextField(~gremMapWindow, Rect(160, 25, 40, 15)).string_("LFO4");
		TextField(~gremMapWindow, Rect(210, 25, 40, 15)).string_("LFO5");
		TextField(~gremMapWindow, Rect(260, 25, 40, 15)).string_("LFO6");
		TextField(~gremMapWindow, Rect(310, 25, 40, 15)).string_("LFO7");
		TextField(~gremMapWindow, Rect(360, 25, 40, 15)).string_("LFO8");
		TextField(~gremMapWindow, Rect(410, 25, 40, 15)).string_("LFO9");
		TextField(~gremMapWindow, Rect(460, 25, 40, 15)).string_("LFO10");
		TextField(~gremMapWindow, Rect(510, 5, 65, 15)).string_("LFO Amp");
		TextField(~gremMapWindow, Rect(510, 25, 40, 15)).string_("LFO1");
		TextField(~gremMapWindow, Rect(560, 25, 40, 15)).string_("LFO2");
		TextField(~gremMapWindow, Rect(610, 25, 40, 15)).string_("LFO3");
		TextField(~gremMapWindow, Rect(660, 25, 40, 15)).string_("LFO4");
		TextField(~gremMapWindow, Rect(710, 25, 40, 15)).string_("LFO5");
		TextField(~gremMapWindow, Rect(510, 95, 40, 15)).string_("LFO6");
		TextField(~gremMapWindow, Rect(560, 95, 40, 15)).string_("LFO7");
		TextField(~gremMapWindow, Rect(610, 95, 40, 15)).string_("LFO8");
		TextField(~gremMapWindow, Rect(660, 95, 40, 15)).string_("LFO9");
		TextField(~gremMapWindow, Rect(710, 95, 40, 15)).string_("LFO10");
		TextField(~gremMapWindow, Rect(440, 165, 65, 15)).string_("LFO Freq");
		TextField(~gremMapWindow, Rect(510, 165, 40, 15)).string_("LFO1");
		TextField(~gremMapWindow, Rect(560, 165, 40, 15)).string_("LFO2");
		TextField(~gremMapWindow, Rect(610, 165, 40, 15)).string_("LFO3");
		TextField(~gremMapWindow, Rect(660, 165, 40, 15)).string_("LFO4");
		TextField(~gremMapWindow, Rect(710, 165, 40, 15)).string_("LFO5");
		TextField(~gremMapWindow, Rect(510, 235, 40, 15)).string_("LFO6");
		TextField(~gremMapWindow, Rect(560, 235, 40, 15)).string_("LFO7");
		TextField(~gremMapWindow, Rect(610, 235, 40, 15)).string_("LFO8");
		TextField(~gremMapWindow, Rect(660, 235, 40, 15)).string_("LFO9");
		TextField(~gremMapWindow, Rect(710, 235, 40, 15)).string_("LFO10");
		lfo1Button = Button(~gremMapWindow, Rect(10, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo2Button = Button(~gremMapWindow, Rect(60, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo3Button = Button(~gremMapWindow, Rect(110, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo4Button = Button(~gremMapWindow, Rect(160, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo5Button = Button(~gremMapWindow, Rect(210, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo6Button = Button(~gremMapWindow, Rect(260, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo7Button = Button(~gremMapWindow, Rect(310, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo8Button = Button(~gremMapWindow, Rect(360, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo9Button = Button(~gremMapWindow, Rect(410, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo10Button = Button(~gremMapWindow, Rect(460, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo1Amp = Button(~gremMapWindow, Rect(510, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo2Amp = Button(~gremMapWindow, Rect(560, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo3Amp = Button(~gremMapWindow, Rect(610, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo4Amp = Button(~gremMapWindow, Rect(660, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo5Amp = Button(~gremMapWindow, Rect(710, 45, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo6Amp = Button(~gremMapWindow, Rect(510, 115, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo7Amp = Button(~gremMapWindow, Rect(560, 115, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo8Amp = Button(~gremMapWindow, Rect(610, 115, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo9Amp = Button(~gremMapWindow, Rect(660, 115, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo10Amp = Button(~gremMapWindow, Rect(710, 115, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo1Freq = Button(~gremMapWindow, Rect(510, 185, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo2Freq = Button(~gremMapWindow, Rect(560, 185, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo3Freq = Button(~gremMapWindow, Rect(610, 185, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo4Freq = Button(~gremMapWindow, Rect(660, 185, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo5Freq = Button(~gremMapWindow, Rect(710, 185, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo6Freq = Button(~gremMapWindow, Rect(510, 255, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo7Freq = Button(~gremMapWindow, Rect(560, 255, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo8Freq = Button(~gremMapWindow, Rect(610, 255, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo9Freq = Button(~gremMapWindow, Rect(660, 255, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		lfo10Freq = Button(~gremMapWindow, Rect(710, 255, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		TextField(~gremMapWindow, Rect(10, 95, 55, 15)).string_("Reverb 1");
		TextField(~gremMapWindow, Rect(10, 115, 40, 15)).string_("Vol");
		TextField(~gremMapWindow, Rect(60, 115, 40, 15)).string_("Mix");
		TextField(~gremMapWindow, Rect(110, 115, 40, 15)).string_("Room");
		TextField(~gremMapWindow, Rect(160, 115, 40, 15)).string_("Damp");
		TextField(~gremMapWindow, Rect(210, 115, 40, 15)).string_("Mod");
		TextField(~gremMapWindow, Rect(260, 115, 40, 15)).string_("Freq");

		r1VolButton = Button(~gremMapWindow, Rect(10, 135, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		r1MixButton = Button(~gremMapWindow, Rect(60, 135, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		r1RoomButton = Button(~gremMapWindow, Rect(110, 135, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		r1DampButton = Button(~gremMapWindow, Rect(160, 135, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		r1ModButton = Button(~gremMapWindow, Rect(210, 135, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		r1FreqButton = Button(~gremMapWindow, Rect(260, 135, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);

		TextField(~gremMapWindow, Rect(10, 180, 55, 15)).string_("Reverb 2");
		TextField(~gremMapWindow, Rect(10, 200, 40, 15)).string_("Vol");
		TextField(~gremMapWindow, Rect(60, 200, 40, 15)).string_("Mix");
		TextField(~gremMapWindow, Rect(110, 200, 40, 15)).string_("Room");
		TextField(~gremMapWindow, Rect(160, 200, 40, 15)).string_("Damp");
		TextField(~gremMapWindow, Rect(210, 200, 40, 15)).string_("Mod");
		TextField(~gremMapWindow, Rect(260, 200, 40, 15)).string_("Freq");

		r2VolButton = Button(~gremMapWindow, Rect(10, 220, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		r2MixButton = Button(~gremMapWindow, Rect(60, 220, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		r2RoomButton = Button(~gremMapWindow, Rect(110, 220, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		r2DampButton = Button(~gremMapWindow, Rect(160, 220, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		r2ModButton = Button(~gremMapWindow, Rect(210, 220, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		r2FreqButton = Button(~gremMapWindow, Rect(260, 220, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);

		TextField(~gremMapWindow, Rect(10, 265, 55, 15)).string_("Delay");
		TextField(~gremMapWindow, Rect(10, 285, 40, 15)).string_("Vol");
		TextField(~gremMapWindow, Rect(60, 285, 40, 15)).string_("Mix");
		TextField(~gremMapWindow, Rect(110, 285, 40, 15)).string_("Time");

		dVolButton = Button(~gremMapWindow, Rect(10, 305, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		dMixButton = Button(~gremMapWindow, Rect(60, 305, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		dTimeButton = Button(~gremMapWindow, Rect(110, 305, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);

		TextField(~gremMapWindow, Rect(10, 350, 55, 15)).string_("Filter");
		TextField(~gremMapWindow, Rect(10, 370, 40, 15)).string_("Vol");
		TextField(~gremMapWindow, Rect(60, 370, 40, 15)).string_("Res");
		TextField(~gremMapWindow, Rect(110, 370, 40, 15)).string_("Freq");

		fVolButton = Button(~gremMapWindow, Rect(10, 390, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		fResButton = Button(~gremMapWindow, Rect(60, 390, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		fFreqButton = Button(~gremMapWindow, Rect(110, 390, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);

		TextField(~gremMapWindow, Rect(10, 435, 55, 15)).string_("Distortion");
		TextField(~gremMapWindow, Rect(10, 455, 40, 15)).string_("Vol");
		TextField(~gremMapWindow, Rect(60, 455, 40, 15)).string_("Drive");

		diVolButton = Button(~gremMapWindow, Rect(10, 475, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		diDriveButton = Button(~gremMapWindow, Rect(60, 475, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);

		TextField(~gremMapWindow, Rect(10, 520, 40, 15)).string_("Mixer");
		TextField(~gremMapWindow, Rect(10, 540, 40, 15)).string_("Main");
		TextField(~gremMapWindow, Rect(60, 540, 40, 15)).string_("Drum");
		TextField(~gremMapWindow, Rect(110, 540, 40, 15)).string_("Synth");
		TextField(~gremMapWindow, Rect(160, 540, 40, 15)).string_("Alt1");
		TextField(~gremMapWindow, Rect(210, 540, 40, 15)).string_("Alt2");
		TextField(~gremMapWindow, Rect(260, 540, 40, 15)).string_("Alt3");
		TextField(~gremMapWindow, Rect(310, 540, 40, 15)).string_("Clip");

		mainButton = Button(~gremMapWindow, Rect(10, 560, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		drumButton = Button(~gremMapWindow, Rect(60, 560, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		synthButton = Button(~gremMapWindow, Rect(110, 560, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		alt1Button = Button(~gremMapWindow, Rect(160, 560, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		alt2Button = Button(~gremMapWindow, Rect(210, 560, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		alt3Button = Button(~gremMapWindow, Rect(260, 560, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);
		clipButton = Button(~gremMapWindow, Rect(310, 560, 40, 40)).states_([["", Color(), Color(0.15, 0.15, 0.15)]]);


		~lfoButtons = [lfo1Button, lfo2Button, lfo3Button, lfo4Button, lfo5Button, lfo6Button, lfo7Button, lfo8Button, lfo9Button, lfo10Button];
		~mapButtons = [lfo1Button, lfo2Button, lfo3Button, lfo4Button, lfo5Button, lfo6Button, lfo7Button, lfo8Button, lfo9Button, lfo10Button, lfo1Amp, lfo2Amp, lfo3Amp, lfo4Amp, lfo5Amp, lfo6Amp, lfo7Amp, lfo8Amp, lfo9Amp, lfo10Amp, lfo1Freq, lfo2Freq, lfo3Freq, lfo4Freq, lfo5Freq, lfo6Freq, lfo7Freq, lfo8Freq, lfo9Freq, lfo10Freq, r1VolButton, r1MixButton, r1RoomButton, r1DampButton, r1ModButton, r1FreqButton, r2VolButton, r2MixButton, r2RoomButton, r2DampButton, r2ModButton, r2FreqButton, dVolButton, dMixButton, dTimeButton, fVolButton, fResButton, fFreqButton, diVolButton, diDriveButton, mainButton, drumButton, synthButton, alt1Button, alt2Button, alt3Button, clipButton];

		lfo1Button.action_({
			if(~mapMode == false){
			turnGreen(this);
			lfo1Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo1Bus;
			};
			if(~mapMode.isNil){
				turnGreen(this);
			lfo1Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo1Bus;
			};
			if(~mapMode == true){
				if(~lfoMap != ~gremLfo1Bus){
					~useLfoa = ~lfoMap;
				Task({ inf.do{
						~lfo1Slider.valueAction_(~lfo1Slider.value + (~useLfoa.getSynchronous * 0.33));
				wait(0.05);
				}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
				if(~lfoMap == ~gremLfo1Bus){
					"Can't map LFO to itself"
				};
			};
		});

		lfo2Button.action_({
			if(~mapMode == false){
			turnGreen(this);
			lfo2Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo2Bus;
			};
			if(~mapMode.isNil){
				turnGreen(this);
			lfo2Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo2Bus;
			};
			if(~mapMode == true){
				if(~lfoMap != ~gremLfo2Bus){
					~useLfob = ~lfoMap;
				Task({ inf.do{
				~lfo2Slider.valueAction_(~lfo2Slider.value + (~useLfob.getSynchronous * 0.33));
				wait(0.05);
				}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
				if(~lfoMap == ~gremLfo2Bus){
					"Can't map LFO to itself"
				};
			};
		});
		lfo3Button.action_({
			if(~mapMode == false){
			turnGreen(this);
			lfo3Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo3Bus;
			};
			if(~mapMode.isNil){
				turnGreen(this);
			lfo3Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo3Bus;
			};
			if(~mapMode == true){
				if(~lfoMap != ~gremLfo3Bus){
					~useLfoc = ~lfoMap;
				Task({ inf.do{
				~lfo3Slider.valueAction_(~lfo3Slider.value + (~useLfoc.getSynchronous * 0.33));
				wait(0.05);
				}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
				if(~lfoMap == ~gremLfo3Bus){
					"Can't map LFO to itself"
				};
			};
		});

		lfo4Button.action_({
			if(~mapMode == false){
			turnGreen(this);
			lfo4Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo4Bus;
			};
			if(~mapMode.isNil){
				turnGreen(this);
			lfo4Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo4Bus;
			};
			if(~mapMode == true){
				if(~lfoMap != ~gremLfo4Bus){
					~useLfod = ~lfoMap;
				Task({ inf.do{
				~lfo4Slider.valueAction_(~lfo4Slider.value + (~useLfod.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
				if(~lfoMap == ~gremLfo4Bus){
					"Can't map LFO to itself"
				};
			};
		});

		lfo5Button.action_({
			if(~mapMode == false){
			turnGreen(this);
			lfo5Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo5Bus;
			};
			if(~mapMode.isNil){
				turnGreen(this);
			lfo5Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo5Bus;
			};
			if(~mapMode == true){
				if(~lfoMap != ~gremLfo5Bus){
					~useLfoe = ~lfoMap;
				Task({ inf.do{
				~lfo5Slider.valueAction_(~lfo5Slider.value + (~useLfoe.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
				if(~lfoMap == ~gremLfo5Bus){
					"Can't map LFO to itself"
				};
			};
		});

		lfo6Button.action_({
			if(~mapMode == false){
			turnGreen(this);
			lfo6Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo6Bus;
			};
			if(~mapMode.isNil){
				turnGreen(this);
			lfo6Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo6Bus;
			};
			if(~mapMode == true){
				if(~lfoMap != ~gremLfo6Bus){
					~useLfof = ~lfoMap;
				Task({ inf.do{
				~lfo6Slider.valueAction_(~lfo6Slider.value + (~useLfof.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
				if(~lfoMap == ~gremLfo6Bus){
					"Can't map LFO to itself"
				};
			};
		});

		lfo7Button.action_({
			if(~mapMode == false){
			turnGreen(this);
			lfo7Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo7Bus;
			};
			if(~mapMode.isNil){
				turnGreen(this);
			lfo4Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo7Bus;
			};
			if(~mapMode == true){
				if(~lfoMap != ~gremLfo7Bus){
					~useLfog = ~lfoMap;
				Task({ inf.do{
				~lfo7Slider.valueAction_(~lfo7Slider.value + (~useLfog.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
				if(~lfoMap == ~gremLfo7Bus){
					"Can't map LFO to itself"
				};
			};
		});

		lfo8Button.action_({
			if(~mapMode == false){
			turnGreen(this);
			lfo8Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo8Bus;
			};
			if(~mapMode.isNil){
				turnGreen(this);
			lfo8Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo8Bus;
			};
			if(~mapMode == true){
				if(~lfoMap != ~gremLfo8Bus){
					~useLfoh = ~lfoMap;
				Task({ inf.do{
				~lfo8Slider.valueAction_(~lfo8Slider.value + (~useLfoh.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
				if(~lfoMap == ~gremLfo8Bus){
					"Can't map LFO to itself"
				};
			};
		});

		lfo9Button.action_({
			if(~mapMode == false){
			turnGreen(this);
			lfo9Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo9Bus;
			};
			if(~mapMode.isNil){
				turnGreen(this);
			lfo9Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo9Bus;
			};
			if(~mapMode == true){
				if(~lfoMap != ~gremLfo9Bus){
					~useLfoi = ~lfoMap;
				Task({ inf.do{
				~lfo9Slider.valueAction_(~lfo9Slider.value + (~useLfoi.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
				if(~lfoMap == ~gremLfo9Bus){
					"Can't map LFO to itself"
				};
			};
		});

		lfo10Button.action_({
			if(~mapMode == false){
			turnGreen(this);
			lfo10Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo10Bus;
			};
			if(~mapMode.isNil){
				turnGreen(this);
			lfo10Button.states_([["", Color.red, Color.red]]);
			~mapMode = true;
			~lfoMap = ~gremLfo10Bus;
			};
			if(~mapMode == true){
				if(~lfoMap != ~gremLfo10Bus){
					~useLfoj = ~lfoMap;
				Task({ inf.do{
				~lfo10Slider.valueAction_(~lfo10Slider.value + (~useLfoj.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
				if(~lfoMap == ~gremLfo10Bus){
					"Can't map LFO to itself"
				};
			};
		});

		lfo1Amp.action_({
			if(~mapMode == true){
				~useLfok = ~lfoMap;
				Task({ inf.do{
				~lfo1Slider.valueAction_(~lfo1Slider.value + (~useLfok.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo2Amp.action_({
			if(~mapMode == true){
				~useLfol = ~lfoMap;
				Task({ inf.do{
				~lfo2Slider.valueAction_(~lfo2Slider.value + (~useLfol.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo3Amp.action_({
			if(~mapMode == true){
				~useLfom = ~lfoMap;
				Task({ inf.do{
				~lfo3Slider.valueAction_(~lfo3Slider.value + (~useLfom.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo4Amp.action_({
			if(~mapMode == true){
				~useLfon = ~lfoMap;
				Task({ inf.do{
				~lfo4Slider.valueAction_(~lfo4Slider.value + (~useLfon.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo5Amp.action_({
			if(~mapMode == true){
				~useLfoo = ~lfoMap;
				Task({ inf.do{
				~lfo5Slider.valueAction_(~lfo5Slider.value + (~useLfoo.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo6Amp.action_({
			if(~mapMode == true){
				~useLfop = ~lfoMap;
				Task({ inf.do{
				~lfo6Slider.valueAction_(~lfo6Slider.value + (~useLfop.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo7Amp.action_({
			if(~mapMode == true){
				~useLfoq = ~lfoMap;
				Task({ inf.do{
				~lfo7Slider.valueAction_(~lfo7Slider.value + (~useLfoq.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo8Amp.action_({
			if(~mapMode == true){
				~useLfor = ~lfoMap;
				Task({ inf.do{
				~lfo8Slider.valueAction_(~lfo8Slider.value + (~useLfor.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo9Amp.action_({
			if(~mapMode == true){
				~useLfos = ~lfoMap;
				Task({ inf.do{
				~lfo9Slider.valueAction_(~lfo9Slider.value + (~useLfos.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo10Amp.action_({
			if(~mapMode == true){
				~useLfot = ~lfoMap;
				Task({ inf.do{
				~lfo10Slider.valueAction_(~lfo10Slider.value + (~useLfot.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo1Freq.action_({
			if(~mapMode == true){
				~useLfou = ~lfoMap;
				Task({ inf.do{
				~lfo1Knob.valueAction_(~lfo1Knob.value + (~useLfou.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo2Freq.action_({
			if(~mapMode == true){
				~useLfov = ~lfoMap;
				Task({ inf.do{
				~lfo2Knob.valueAction_(~lfo2Knob.value + (~useLfov.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo3Freq.action_({
			if(~mapMode == true){
				~useLfow = ~lfoMap;
				Task({ inf.do{
				~lfo3Knob.valueAction_(~lfo3Knob.value + (~useLfow.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo4Freq.action_({
			if(~mapMode == true){
				~useLfox = ~lfoMap;
				Task({ inf.do{
				~lfo4Knob.valueAction_(~lfo4Knob.value + (~useLfox.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo5Freq.action_({
			if(~mapMode == true){
				~useLfoy = ~lfoMap;
				Task({ inf.do{
				~lfo5Knob.valueAction_(~lfo5Knob.value + (~useLfoy.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo6Freq.action_({
			if(~mapMode == true){
				~useLfoz = ~lfoMap;
				Task({ inf.do{
				~lfo6Knob.valueAction_(~lfo6Knob.value + (~useLfoz.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo7Freq.action_({
			if(~mapMode == true){
				~useLfo1 = ~lfoMap;
				Task({ inf.do{
				~lfo7Knob.valueAction_(~lfo7Knob.value + (~useLfo1.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo8Freq.action_({
			if(~mapMode == true){
				~useLfo2 = ~lfoMap;
				Task({ inf.do{
				~lfo8Knob.valueAction_(~lfo8Knob.value + (~useLfo2.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo9Freq.action_({
			if(~mapMode == true){
				~useLfo3 = ~lfoMap;
				Task({ inf.do{
				~lfo9Knob.valueAction_(~lfo9Knob.value + (~useLfo3.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		lfo10Freq.action_({
			if(~mapMode == true){
				~useLfo4 = ~lfoMap;
				Task({ inf.do{
				~lfo10Knob.valueAction_(~lfo10Knob.value + (~useLfo4.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		r1VolButton.action_({
			if(~mapMode == true){
				~useLfo5 = ~lfoMap;
				Task({ inf.do{
				~r1MulSlider.valueAction_(~r1MulSlider.value + (~useLfo5.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		r1MixButton.action_({
			if(~mapMode == true){
				~useLfo6 = ~lfoMap;
				Task({ inf.do{
				~r1MixSlider.valueAction_(~r1MixSlider.value + (~useLfo6.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		r1RoomButton.action_({
			if(~mapMode == true){
				~useLfo7 = ~lfoMap;
				Task({ inf.do{
				~r1RoomSlider.valueAction_(~r1RoomSlider.value + (~useLfo7.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		r1DampButton.action_({
			if(~mapMode == true){
				~useLfo8 = ~lfoMap;
				Task({ inf.do{
				~r1DampSlider.valueAction_(~r1DampSlider.value + (~useLfo8.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		r1ModButton.action_({
			if(~mapMode == true){
				~useLfo9 = ~lfoMap;
				Task({ inf.do{
				~r1AmpSlider.valueAction_(~r1AmpSlider.value + (~useLfo9.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		r1FreqButton.action_({
			if(~mapMode == true){
				~useLfo10 = ~lfoMap;
				Task({ inf.do{
				~r1FreqKnob.valueAction_(~r1FreqKnob.value + (~useLfo10.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		r2VolButton.action_({
			if(~mapMode == true){
				~useLfo11 = ~lfoMap;
				Task({ inf.do{
				~r2MulSlider.valueAction_(~r2MulSlider.value + (~useLfo11.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		r2MixButton.action_({
			if(~mapMode == true){
				~useLfo12 = ~lfoMap;
				Task({ inf.do{
				~r2MixSlider.valueAction_(~r2MixSlider.value + (~useLfo12.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		r2RoomButton.action_({
			if(~mapMode == true){
				~useLfo13 = ~lfoMap;
				Task({ inf.do{
				~r2RoomSlider.valueAction_(~r2RoomSlider.value + (~useLfo13.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		r2DampButton.action_({
			if(~mapMode == true){
				~useLfo14 = ~lfoMap;
				Task({ inf.do{
				~r2DampSlider.valueAction_(~r2DampSlider.value + (~useLfo14.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		r2ModButton.action_({
			if(~mapMode == true){
				~useLfo15 = ~lfoMap;
				Task({ inf.do{
				~r2AmpSlider.valueAction_(~r2AmpSlider.value + (~useLfo15.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		r2FreqButton.action_({
			if(~mapMode == true){
				~useLfo16 = ~lfoMap;
				Task({ inf.do{
				~r2FreqKnob.valueAction_(~r2FreqKnob.value + (~useLfo16.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		mainButton.action_({
			if(~mapMode == true){
				~useLfo17 = ~lfoMap;
				Task({ inf.do{
				~mainSlider.valueAction_(~mainSlider.value + (~useLfo17.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		drumButton.action_({
			if(~mapMode == true){
				~useLfo18 = ~lfoMap;
				Task({ inf.do{
				~drumSlider.valueAction_(~drumSlider.value + (~useLfo18.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		synthButton.action_({
			if(~mapMode == true){
				~useLfo19 = ~lfoMap;
				Task({ inf.do{
				~synthSlider.valueAction_(~synthSlider.value + (~useLfo19.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		alt1Button.action_({
			if(~mapMode == true){
				~useLfo20 = ~lfoMap;
				Task({ inf.do{
				~alt1Slider.valueAction_(~alt1Slider.value + (~useLfo20.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		alt2Button.action_({
			if(~mapMode == true){
				~useLfo21 = ~lfoMap;
				Task({ inf.do{
				~alt2Slider.valueAction_(~alt2Slider.value + (~useLfo21.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		alt3Button.action_({
			if(~mapMode == true){
				~useLfo22 = ~lfoMap;
				Task({ inf.do{
				~alt3Slider.valueAction_(~alt3Slider.value + (~useLfo22.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		dVolButton.action_({
			if(~mapMode == true){
				~useLfo23 = ~lfoMap;
				Task({ inf.do{
				~dMulSlider.valueAction_(~dMulSlider.value + (~useLfo23.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		dMixButton.action_({
			if(~mapMode == true){
				~useLfo24 = ~lfoMap;
				Task({ inf.do{
				~dMixSlider.valueAction_(~dMixSlider.value + (~useLfo24.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		dTimeButton.action_({
			if(~mapMode == true){
				~useLfo25 = ~lfoMap;
				Task({ inf.do{
				~dTimeKnob.valueAction_(~dTimeKnob.value + (~useLfo25.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		fVolButton.action_({
			if(~mapMode == true){
				~useLfo26 = ~lfoMap;
				Task({ inf.do{
				~fMulSlider.valueAction_(~fMulSlider.value + (~useLfo26.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		fResButton.action_({
			if(~mapMode == true){
				~useLfo27 = ~lfoMap;
				Task({ inf.do{
				~fResSlider.valueAction_(~fResSlider.value + (~useLfo27.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		fFreqButton.action_({
			if(~mapMode == true){
				~useLfo28 = ~lfoMap;
				Task({ inf.do{
				~fFreqKnob.valueAction_(~fFreqKnob.value + (~useLfo28.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		diVolButton.action_({
			if(~mapMode == true){
				~useLfo29 = ~lfoMap;
				Task({ inf.do{
				~diMulSlider.valueAction_(~diMulSlider.value + (~useLfo29.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		diDriveButton.action_({
			if(~mapMode == true){
				~useLfo31 = ~lfoMap;
				Task({ inf.do{
				~diDriveKnob.valueAction_(~diDriveKnob.value + (~useLfo31.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

		clipButton.action_({
			if(~mapMode == true){
				~useLfo32 = ~lfoMap;
				Task({ inf.do{
				~clipSlider.valueAction_(~clipSlider.value + (~useLfo32.getSynchronous * 0.33));
				wait(0.05);
					}}).play(AppClock);
					turnDefault(this);
					~mapMode = false;
				};
		});

	}

	*turnGreen {
		~greenIndex = 0;
		~mapButtons.size.do{
			~mapButtons[~greenIndex].states_([["", Color.green, Color.green]]);
				~greenIndex = ~greenIndex + 1;
		}
	}

	*turnDefault {
		~defaultIndex = 0;
		~mapButtons.size.do{
			~mapButtons[~defaultIndex].states_([["", Color(0.15, 0.15, 0.15), Color(0.15, 0.15, 0.15)]]);
				~defaultIndex = ~defaultIndex + 1;
		}
	}


}

