package com.teamwidget.controller;

import com.teamwidget.model.CandidateApplication;
import com.teamwidget.model.TeamRequest;
import com.teamwidget.service.CandidateApplicationService;
import com.teamwidget.service.TeamRequestService;
import com.teamwidget.web.ApplicationForm;
import com.teamwidget.web.WidgetApplicationResponse;
import com.teamwidget.web.WidgetApplicationStatusResponse;
import com.teamwidget.web.WidgetSkillCriterionResponse;
import com.teamwidget.web.WidgetViewResponse;
import jakarta.validation.Valid;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.springframework.http.CacheControl;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class WidgetEmbedController {

    private final TeamRequestService teamRequestService;
    private final CandidateApplicationService candidateApplicationService;

    public WidgetEmbedController(TeamRequestService teamRequestService, CandidateApplicationService candidateApplicationService) {
        this.teamRequestService = teamRequestService;
        this.candidateApplicationService = candidateApplicationService;
    }

    @GetMapping(value = "/widgets.embed.js", produces = "application/javascript;charset=UTF-8")
    public ResponseEntity<String> embedScript() {
        String script = """
                (() => {
                    const script = document.currentScript;
                    const slug = script?.dataset.teamWidget;
                    if (!slug) {
                        console.error('Team widget slug is required: <script src="/widgets.embed.js" data-team-widget="team-slug"></script>');
                        return;
                    }

                    const origin = new URL(script.src, window.location.href).origin;
                    const text = {
                        show: '\\u041f\\u043e\\u043a\\u0430\\u0437\\u0430\\u0442\\u044c \\u043d\\u0430\\u0431\\u043e\\u0440 \\u0432 \\u043a\\u043e\\u043c\\u0430\\u043d\\u0434\\u0443',
                        hide: '\\u0421\\u043a\\u0440\\u044b\\u0442\\u044c \\u043d\\u0430\\u0431\\u043e\\u0440 \\u0432 \\u043a\\u043e\\u043c\\u0430\\u043d\\u0434\\u0443',
                        requestLabel: '\\u041d\\u0430\\u0431\\u043e\\u0440 \\u0432 \\u043a\\u043e\\u043c\\u0430\\u043d\\u0434\\u0443',
                        team: '\\u041a\\u043e\\u043c\\u0430\\u043d\\u0434\\u0430',
                        commitment: '\\u0412\\u043e\\u0432\\u043b\\u0435\\u0447\\u0451\\u043d\\u043d\\u043e\\u0441\\u0442\\u044c',
                        slots: '\\u041c\\u0435\\u0441\\u0442',
                        unavailable: '\\u0417\\u0430\\u044f\\u0432\\u043a\\u0438 \\u0441\\u0435\\u0439\\u0447\\u0430\\u0441 \\u043d\\u0435 \\u043f\\u0440\\u0438\\u043d\\u0438\\u043c\\u0430\\u044e\\u0442\\u0441\\u044f.',
                        admin: '\\u041f\\u0430\\u043d\\u0435\\u043b\\u044c \\u0442\\u0438\\u043c\\u043b\\u0438\\u0434\\u0430',
                        back: '\\u041d\\u0430\\u0437\\u0430\\u0434 \\u043a \\u043e\\u043f\\u0438\\u0441\\u0430\\u043d\\u0438\\u044e',
                        fullName: '\\u0418\\u043c\\u044f \\u0438 \\u0444\\u0430\\u043c\\u0438\\u043b\\u0438\\u044f',
                        email: 'Email',
                        telegram: 'Telegram',
                        experience: '\\u0423\\u0440\\u043e\\u0432\\u0435\\u043d\\u044c \\u043e\\u043f\\u044b\\u0442\\u0430',
                        choose: '\\u0412\\u044b\\u0431\\u0435\\u0440\\u0438\\u0442\\u0435 \\u0432\\u0430\\u0440\\u0438\\u0430\\u043d\\u0442',
                        portfolio: '\\u041f\\u043e\\u0440\\u0442\\u0444\\u043e\\u043b\\u0438\\u043e',
                        motivation: '\\u041f\\u043e\\u0447\\u0435\\u043c\\u0443 \\u0438\\u043c\\u0435\\u043d\\u043d\\u043e \\u0432\\u044b',
                        skills: '\\u041e\\u0446\\u0435\\u043d\\u0438\\u0442\\u0435 \\u0437\\u043d\\u0430\\u043d\\u0438\\u044f',
                        submit: '\\u041e\\u0442\\u043f\\u0440\\u0430\\u0432\\u0438\\u0442\\u044c \\u0437\\u0430\\u044f\\u0432\\u043a\\u0443',
                        sending: '\\u041e\\u0442\\u043f\\u0440\\u0430\\u0432\\u043b\\u044f\\u0435\\u043c...',
                        sent: '\\u0417\\u0430\\u044f\\u0432\\u043a\\u0430 \\u043e\\u0442\\u043f\\u0440\\u0430\\u0432\\u043b\\u0435\\u043d\\u0430. \\u041a\\u043e\\u043c\\u0430\\u043d\\u0434\\u0430 \\u0443\\u0432\\u0438\\u0434\\u0438\\u0442 \\u0435\\u0451 \\u0432 \\u043f\\u0430\\u043d\\u0435\\u043b\\u0438 \\u0442\\u0438\\u043c\\u043b\\u0438\\u0434\\u0430.',
                        error: '\\u041f\\u0440\\u043e\\u0432\\u0435\\u0440\\u044c\\u0442\\u0435 \\u043f\\u043e\\u043b\\u044f \\u0444\\u043e\\u0440\\u043c\\u044b.',
                        draftRestored: '\\u0427\\u0435\\u0440\\u043d\\u043e\\u0432\\u0438\\u043a \\u0432\\u043e\\u0441\\u0441\\u0442\\u0430\\u043d\\u043e\\u0432\\u043b\\u0435\\u043d.',
                        statusTitle: '\\u0421\\u0442\\u0430\\u0442\\u0443\\u0441 \\u0432\\u0430\\u0448\\u0435\\u0439 \\u0437\\u0430\\u044f\\u0432\\u043a\\u0438',
                        statusLoading: '\\u041f\\u0440\\u043e\\u0432\\u0435\\u0440\\u044f\\u0435\\u043c \\u0441\\u0442\\u0430\\u0442\\u0443\\u0441...',
                        statusRecovery: '\\u0412\\u043e\\u0441\\u0441\\u0442\\u0430\\u043d\\u043e\\u0432\\u0438\\u0442\\u044c \\u0441\\u0442\\u0430\\u0442\\u0443\\u0441 \\u043f\\u043e email',
                        statusRecoveryHint: '\\u0415\\u0441\\u043b\\u0438 \\u0432\\u044b \\u043e\\u0447\\u0438\\u0441\\u0442\\u0438\\u043b\\u0438 cookies, \\u0443\\u043a\\u0430\\u0436\\u0438\\u0442\\u0435 email \\u0438\\u0437 \\u0437\\u0430\\u044f\\u0432\\u043a\\u0438.',
                        statusRecoverySubmit: '\\u041d\\u0430\\u0439\\u0442\\u0438 \\u0441\\u0442\\u0430\\u0442\\u0443\\u0441',
                        statusNotFound: '\\u0417\\u0430\\u044f\\u0432\\u043a\\u0430 \\u0441 \\u0442\\u0430\\u043a\\u0438\\u043c email \\u043d\\u0435 \\u043d\\u0430\\u0439\\u0434\\u0435\\u043d\\u0430.'
                    };

                    const styleId = 'team-recruitment-widget-style';
                    if (!document.getElementById(styleId)) {
                        const style = document.createElement('style');
                        style.id = styleId;
                        style.textContent = `
                            .team-recruitment-widget{position:fixed;right:28px;bottom:28px;z-index:2147483000;width:min(440px,calc(100vw - 36px));display:grid;justify-items:end;gap:12px;font-family:Bahnschrift,Trebuchet MS,sans-serif;color:#eef3ff}
                            .team-recruitment-widget *{box-sizing:border-box}
                            .team-recruitment-widget__button{display:inline-flex;align-items:center;gap:10px;min-height:52px;padding:.85rem 1rem;border:1px solid rgba(222,231,255,.14);border-radius:999px;background:rgba(23,34,55,.96);color:#eef3ff;box-shadow:0 18px 40px rgba(0,0,0,.34);font:inherit;font-weight:800;cursor:pointer}
                            .team-recruitment-widget__button:disabled{cursor:not-allowed;opacity:.62}
                            .team-recruitment-widget__dot{width:10px;height:10px;border-radius:50%;background:#58d2a5;box-shadow:0 0 0 5px rgba(88,210,165,.14)}
                            .team-recruitment-widget--reviewing .team-recruitment-widget__dot{background:#f0b36f;box-shadow:0 0 0 5px rgba(240,179,111,.14)}
                            .team-recruitment-widget--paused .team-recruitment-widget__dot,.team-recruitment-widget--closed .team-recruitment-widget__dot{background:#f07878;box-shadow:0 0 0 5px rgba(240,120,120,.14)}
                            .team-recruitment-widget__chevron{width:10px;height:10px;border-right:2px solid currentColor;border-bottom:2px solid currentColor;transform:translateY(-2px) rotate(45deg);transition:transform .22s ease}
                            .team-recruitment-widget--expanded .team-recruitment-widget__chevron{transform:translateY(2px) rotate(225deg)}
                            .team-recruitment-widget__panel{display:grid;gap:16px;width:100%;max-height:0;opacity:0;overflow:hidden;padding:0 22px;border:1px solid rgba(222,231,255,.14);border-radius:24px;background:rgba(23,34,55,.98);box-shadow:0 28px 70px rgba(0,0,0,.44);transform:translateY(10px);transition:max-height .35s ease,opacity .25s ease,transform .25s ease,padding .25s ease}
                            .team-recruitment-widget--expanded .team-recruitment-widget__panel{max-height:min(760px,calc(100vh - 128px));opacity:1;padding:22px;transform:translateY(0);overflow-y:auto;overscroll-behavior:contain}
                            .team-recruitment-widget__panel::-webkit-scrollbar{width:8px}.team-recruitment-widget__panel::-webkit-scrollbar-thumb{background:rgba(222,231,255,.22);border-radius:999px}
                            .team-recruitment-widget__header{display:flex;justify-content:space-between;align-items:flex-start;gap:16px}
                            .team-recruitment-widget__label{color:#aab6cc;text-transform:uppercase;letter-spacing:.14em;font-size:.8rem}
                            .team-recruitment-widget__panel h2{margin:0;font-family:Rockwell,Georgia,serif;font-size:1.45rem;line-height:1.12}
                            .team-recruitment-widget__panel p{margin:0;line-height:1.55}
                            .team-recruitment-widget__status{display:inline-flex;align-items:center;justify-content:center;border-radius:999px;padding:.55rem .95rem;font-size:.84rem;font-weight:700;background:rgba(88,210,165,.16);color:#58d2a5;white-space:nowrap}
                            .team-recruitment-widget--reviewing .team-recruitment-widget__status{background:rgba(240,179,111,.16);color:#f0b36f}.team-recruitment-widget--paused .team-recruitment-widget__status,.team-recruitment-widget--closed .team-recruitment-widget__status{background:rgba(240,120,120,.14);color:#f07878}
                            .team-recruitment-widget__meta{display:flex;gap:14px;flex-wrap:wrap}.team-recruitment-widget__meta div{min-width:120px}.team-recruitment-widget__meta span{display:block;margin-bottom:6px;color:#aab6cc;font-size:.88rem}
                            .team-recruitment-widget__chips{display:flex;gap:8px;flex-wrap:wrap}.team-recruitment-widget__chip{display:inline-flex;padding:.55rem .9rem;border-radius:999px;background:rgba(222,231,255,.1);font-size:.9rem;font-weight:700}
                            .team-recruitment-widget__apply,.team-recruitment-widget__submit,.team-recruitment-widget__back{display:inline-flex;align-items:center;justify-content:center;min-height:44px;padding:.78rem 1.15rem;border-radius:999px;border:0;font:inherit;font-weight:800;cursor:pointer;text-decoration:none}
                            .team-recruitment-widget__apply,.team-recruitment-widget__submit{background:linear-gradient(135deg,#e07a4f 0%,#b55235 100%);color:#fff4e8;box-shadow:0 18px 32px rgba(0,0,0,.34)}
                            .team-recruitment-widget__apply,.team-recruitment-widget__submit{width:100%}.team-recruitment-widget__back{justify-self:start;width:auto;min-height:36px;padding:.55rem .85rem;background:rgba(222,231,255,.1);color:#eef3ff}.team-recruitment-widget__note{color:#aab6cc}.team-recruitment-widget__success{padding:12px 14px;border-radius:16px;background:rgba(88,210,165,.14);color:#58d2a5;font-weight:700}.team-recruitment-widget__error{padding:12px 14px;border-radius:16px;background:rgba(240,120,120,.14);color:#f07878;font-weight:700}
                            .team-recruitment-widget__form{display:grid;gap:14px}.team-recruitment-widget__field{display:grid;gap:7px}.team-recruitment-widget__field span{font-weight:800}.team-recruitment-widget__field input,.team-recruitment-widget__field select,.team-recruitment-widget__field textarea{width:100%;border:1px solid rgba(222,231,255,.18);border-radius:14px;padding:.78rem .9rem;background:rgba(12,18,31,.88);color:#eef3ff;font:inherit}.team-recruitment-widget__field textarea{resize:vertical;min-height:110px}.team-recruitment-widget__skill{display:grid;grid-template-columns:1fr 82px;gap:10px;align-items:center;padding:10px;border:1px solid rgba(222,231,255,.12);border-radius:14px;background:rgba(12,18,31,.58)}
                            .team-recruitment-widget__recovery{display:grid;gap:10px;padding:12px;border:1px dashed rgba(222,231,255,.24);border-radius:16px;background:rgba(12,18,31,.52)}.team-recruitment-widget__recovery-title{font-weight:800}.team-recruitment-widget__recovery-row{display:grid;grid-template-columns:1fr auto;gap:8px}.team-recruitment-widget__recovery-row input{width:100%;border:1px solid rgba(222,231,255,.18);border-radius:14px;padding:.78rem .9rem;background:rgba(12,18,31,.88);color:#eef3ff;font:inherit}.team-recruitment-widget__secondary{display:inline-flex;align-items:center;justify-content:center;min-height:42px;padding:.72rem 1rem;border-radius:999px;border:1px solid rgba(222,231,255,.16);background:rgba(222,231,255,.1);color:#eef3ff;font:inherit;font-weight:800;cursor:pointer}
                            .team-recruitment-widget__view{display:grid;gap:16px}.team-recruitment-widget__view[hidden]{display:none}.team-recruitment-widget__admin{position:fixed;right:30px;bottom:92px;z-index:2147482999;width:34px;height:34px;display:inline-flex;align-items:center;justify-content:center;border:1px solid rgba(222,231,255,.1);border-radius:50%;background:rgba(23,34,55,.72);color:rgba(222,231,255,.5);box-shadow:0 10px 24px rgba(0,0,0,.24);font-size:1rem;opacity:.22;text-decoration:none;backdrop-filter:blur(8px)}
                            .team-recruitment-widget__admin:hover,.team-recruitment-widget__admin:focus{opacity:1;color:#eef3ff;background:rgba(23,34,55,.96)}@media(max-width:720px){.team-recruitment-widget{right:18px;bottom:18px;width:calc(100vw - 36px)}.team-recruitment-widget__button{width:100%;justify-content:center}.team-recruitment-widget__admin{right:20px;bottom:82px}}
                        `;
                        document.head.appendChild(style);
                    }

                    const escapeHtml = (value) => String(value ?? '').replace(/[&<>"']/g, (char) => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[char]));
                    const skillRows = (widget) => (widget.skillCriteria || []).map((criterion) => `
                        <label class="team-recruitment-widget__skill">
                            <input type="hidden" name="skillNames" value="${escapeHtml(criterion.name)}">
                            <span>${escapeHtml(criterion.name)} <small>x${escapeHtml(criterion.weight)}</small></span>
                            <input type="number" name="skillRatings" min="1" max="10" value="5" required>
                        </label>
                    `).join('');
                    const experienceOptions = (widget) => (widget.experienceLevelOptions || []).map((option) => `<option value="${escapeHtml(option)}">${escapeHtml(option)}</option>`).join('');

                    fetch(`${origin}/api/widgets/${encodeURIComponent(slug)}`, { credentials: 'omit' })
                        .then((response) => {
                            if (!response.ok) throw new Error(`Widget ${slug} is not available`);
                            return response.json();
                        })
                        .then((widget) => {
                            const adminLink = document.createElement('a');
                            adminLink.className = 'team-recruitment-widget__admin';
                            adminLink.href = `${origin}${widget.leadLoginUrl}`;
                            adminLink.title = text.admin;
                            adminLink.setAttribute('aria-label', text.admin);
                            adminLink.textContent = '\\u2699';
                            document.body.append(adminLink);

                            if (!widget.requestVisible) return;

                            const draftKey = `team-widget:${widget.slug}:draft`;
                            const statusKey = `team-widget:${widget.slug}:application`;
                            const savedApplication = JSON.parse(localStorage.getItem(statusKey) || 'null');
                            const root = document.createElement('div');
                            root.className = `team-recruitment-widget team-recruitment-widget--${widget.statusModifier}`;
                            root.setAttribute('data-team-recruitment-widget', widget.slug);
                            root.innerHTML = `
                                <button class="team-recruitment-widget__button" type="button" ${widget.paused ? 'disabled' : ''} aria-label="${text.show}" aria-expanded="false">
                                    <span class="team-recruitment-widget__dot" aria-hidden="true"></span><span>${escapeHtml(widget.statusLabel)}</span><span class="team-recruitment-widget__chevron" aria-hidden="true"></span>
                                </button>
                                <section class="team-recruitment-widget__panel">
                                    <div class="team-recruitment-widget__view" data-widget-details>
                                        <div class="team-recruitment-widget__header"><div><span class="team-recruitment-widget__label">${text.requestLabel}</span><h2>${escapeHtml(widget.requestTitle)}</h2></div><span class="team-recruitment-widget__status">${escapeHtml(widget.statusLabel)}</span></div>
                                        <p>${escapeHtml(widget.requestSummary)}</p>
                                        <div class="team-recruitment-widget__meta"><div><span>${text.team}</span><strong>${escapeHtml(widget.teamName)}</strong></div><div><span>${text.commitment}</span><strong>${escapeHtml(widget.commitmentLabel)}</strong></div><div><span>${text.slots}</span><strong>${escapeHtml(widget.requestedSlots)}</strong></div></div>
                                        <div class="team-recruitment-widget__chips">${(widget.technologyTags || []).map((tag) => `<span class="team-recruitment-widget__chip">${escapeHtml(tag)}</span>`).join('')}</div>
                                        <p>${escapeHtml(widget.requestDetails)}</p>
                                        ${widget.acceptingApplications ? `<button class="team-recruitment-widget__apply" type="button" data-widget-open-form>${escapeHtml(widget.buttonLabel)}</button>` : `<p class="team-recruitment-widget__note">${text.unavailable}</p>`}
                                    </div>
                                    <div class="team-recruitment-widget__view" data-widget-form-view hidden>
                                        <button class="team-recruitment-widget__back" type="button" data-widget-back>← ${text.back}</button>
                                        <form class="team-recruitment-widget__form" data-widget-form>
                                            <label class="team-recruitment-widget__field"><span>${text.fullName}</span><input name="fullName" maxlength="160" required></label>
                                            <label class="team-recruitment-widget__field"><span>${text.email}</span><input name="email" type="email" required></label>
                                            <label class="team-recruitment-widget__field"><span>${escapeHtml(widget.messengerLabel || text.telegram)}</span><input name="telegram" maxlength="80"></label>
                                            ${widget.experienceLevelEnabled ? `<label class="team-recruitment-widget__field"><span>${text.experience}</span><select name="experienceLevel" required><option value="">${text.choose}</option>${experienceOptions(widget)}</select></label>` : ''}
                                            ${widget.skillCriteria?.length ? `<div class="team-recruitment-widget__field"><span>${text.skills}</span>${skillRows(widget)}</div>` : ''}
                                            <label class="team-recruitment-widget__field"><span>${text.portfolio}</span><input name="portfolioUrl" type="url" maxlength="300" placeholder="${escapeHtml(widget.portfolioPlaceholder || '')}"></label>
                                            <label class="team-recruitment-widget__field"><span>${text.motivation}</span><textarea name="motivation" minlength="40" maxlength="3000" required></textarea></label>
                                            ${widget.statusRecoveryByEmailEnabled ? `<div class="team-recruitment-widget__recovery"><span class="team-recruitment-widget__recovery-title">${text.statusRecovery}</span><p class="team-recruitment-widget__note">${text.statusRecoveryHint}</p><div class="team-recruitment-widget__recovery-row"><input name="statusEmail" type="email" placeholder="email@example.com"><button class="team-recruitment-widget__secondary" type="button" data-widget-status-email>${text.statusRecoverySubmit}</button></div></div>` : ''}
                                            <p class="team-recruitment-widget__note" data-widget-status hidden></p>
                                            <p class="team-recruitment-widget__error" data-widget-error hidden></p>
                                            <p class="team-recruitment-widget__success" data-widget-success hidden></p>
                                            <button class="team-recruitment-widget__submit" type="submit">${text.submit}</button>
                                        </form>
                                    </div>
                                </section>`;

                            document.body.append(root);

                            const panel = root.querySelector('.team-recruitment-widget__panel');
                            const detailsView = root.querySelector('[data-widget-details]');
                            const formView = root.querySelector('[data-widget-form-view]');
                            const toggle = root.querySelector('.team-recruitment-widget__button');
                            const form = root.querySelector('[data-widget-form]');
                            const submitButton = root.querySelector('.team-recruitment-widget__submit');
                            const errorBox = root.querySelector('[data-widget-error]');
                            const successBox = root.querySelector('[data-widget-success]');
                            const statusBox = root.querySelector('[data-widget-status]');

                            const collectDraft = () => {
                                const formData = new FormData(form);
                                return {
                                    fullName: formData.get('fullName') || '',
                                    email: formData.get('email') || '',
                                    telegram: formData.get('telegram') || '',
                                    experienceLevel: formData.get('experienceLevel') || '',
                                    portfolioUrl: formData.get('portfolioUrl') || '',
                                    motivation: formData.get('motivation') || '',
                                    skillRatings: formData.getAll('skillRatings')
                                };
                            };

                            const restoreDraft = () => {
                                const draft = JSON.parse(localStorage.getItem(draftKey) || 'null');
                                if (!draft || !form) return;
                                ['fullName', 'email', 'telegram', 'experienceLevel', 'portfolioUrl', 'motivation'].forEach((name) => {
                                    const field = form.elements[name];
                                    if (field && draft[name]) field.value = draft[name];
                                });
                                Array.from(form.querySelectorAll('[name="skillRatings"]')).forEach((input, index) => {
                                    if (draft.skillRatings?.[index]) input.value = draft.skillRatings[index];
                                });
                                successBox.textContent = text.draftRestored;
                                successBox.hidden = false;
                            };

                            const saveDraft = () => {
                                if (form) localStorage.setItem(draftKey, JSON.stringify(collectDraft()));
                            };

                            const showStatus = (status) => {
                                if (status?.found) {
                                    statusBox.textContent = `${text.statusTitle}: ${status.statusLabel}`;
                                    statusBox.hidden = false;
                                    return true;
                                }
                                statusBox.textContent = text.statusNotFound;
                                statusBox.hidden = false;
                                return false;
                            };

                            const loadApplicationStatus = () => {
                                const saved = JSON.parse(localStorage.getItem(statusKey) || 'null');
                                if (!saved?.trackingToken || !statusBox) return;
                                statusBox.textContent = text.statusLoading;
                                statusBox.hidden = false;
                                fetch(`${origin}/api/widgets/${encodeURIComponent(widget.slug)}/applications/${encodeURIComponent(saved.trackingToken)}/status`)
                                    .then((response) => response.ok ? response.json() : null)
                                    .then(showStatus)
                                    .catch(() => {});
                            };

                            const loadApplicationStatusByEmail = () => {
                                if (!widget.statusRecoveryByEmailEnabled || !statusBox) return;
                                const email = form?.elements?.statusEmail?.value?.trim();
                                if (!email) return;
                                statusBox.textContent = text.statusLoading;
                                statusBox.hidden = false;
                                fetch(`${origin}/api/widgets/${encodeURIComponent(widget.slug)}/applications/status-by-email?email=${encodeURIComponent(email)}`)
                                    .then((response) => response.ok ? response.json() : null)
                                    .then(showStatus)
                                    .catch(() => {
                                        statusBox.textContent = text.statusNotFound;
                                        statusBox.hidden = false;
                                    });
                            };

                            toggle?.addEventListener('click', () => {
                                const expanded = root.classList.toggle('team-recruitment-widget--expanded');
                                toggle.setAttribute('aria-expanded', String(expanded));
                                toggle.setAttribute('aria-label', expanded ? text.hide : text.show);
                            });

                            root.querySelector('[data-widget-open-form]')?.addEventListener('click', () => {
                                detailsView.hidden = true;
                                formView.hidden = false;
                                panel.scrollTop = 0;
                                restoreDraft();
                                loadApplicationStatus();
                            });

                            root.querySelector('[data-widget-back]')?.addEventListener('click', () => {
                                formView.hidden = true;
                                detailsView.hidden = false;
                                panel.scrollTop = 0;
                            });

                            form?.addEventListener('submit', (event) => {
                                event.preventDefault();
                                errorBox.hidden = true;
                                successBox.hidden = true;
                                submitButton.disabled = true;
                                submitButton.textContent = text.sending;

                                const formData = new FormData(form);
                                const payload = {
                                    fullName: formData.get('fullName'),
                                    email: formData.get('email'),
                                    telegram: formData.get('telegram'),
                                    experienceLevel: formData.get('experienceLevel'),
                                    portfolioUrl: formData.get('portfolioUrl'),
                                    motivation: formData.get('motivation'),
                                    skillNames: formData.getAll('skillNames'),
                                    skillRatings: formData.getAll('skillRatings').map((value) => Number(value) || 1)
                                };

                                fetch(`${origin}/api/widgets/${encodeURIComponent(widget.slug)}/applications`, {
                                    method: 'POST',
                                    headers: { 'Content-Type': 'application/json' },
                                    body: JSON.stringify(payload)
                                })
                                    .then(async (response) => {
                                        const result = await response.json().catch(() => null);
                                        if (!response.ok || !result?.success) throw result;
                                        return result;
                                    })
                                    .then((result) => {
                                        form.reset();
                                        localStorage.removeItem(draftKey);
                                        if (result.trackingToken) {
                                            localStorage.setItem(statusKey, JSON.stringify({
                                                trackingToken: result.trackingToken,
                                                applicationId: result.applicationId
                                            }));
                                        }
                                        successBox.textContent = result.message || text.sent;
                                        successBox.hidden = false;
                                        loadApplicationStatus();
                                    })
                                    .catch((result) => {
                                        errorBox.textContent = result?.errors?.join(' ') || result?.message || text.error;
                                        errorBox.hidden = false;
                                    })
                                    .finally(() => {
                                        submitButton.disabled = false;
                                        submitButton.textContent = text.submit;
                                    });
                            });

                            form?.addEventListener('input', saveDraft);
                            root.querySelector('[data-widget-status-email]')?.addEventListener('click', loadApplicationStatusByEmail);
                            if (savedApplication?.trackingToken) {
                                loadApplicationStatus();
                            }
                        })
                        .catch((error) => console.error(error));
                })();
                """;

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noCache())
                .contentType(new MediaType("application", "javascript", StandardCharsets.UTF_8))
                .body(script);
    }

    @ResponseBody
    @GetMapping(value = "/api/widgets/{slug}", produces = "application/json;charset=UTF-8")
    public WidgetViewResponse widgetData(@PathVariable String slug) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        return new WidgetViewResponse(
                teamRequest.getSlug(),
                teamRequest.getTeamName(),
                teamRequest.getRequestTitle(),
                teamRequest.getRequestSummary(),
                teamRequest.getRequestDetails(),
                teamRequest.getCommitmentLabel(),
                teamRequest.getRequestedSlots(),
                teamRequest.getStatus().getLabel(),
                teamRequest.getStatus().getCssModifier(),
                teamRequest.getStatus().isRequestVisible(),
                teamRequest.getStatus().isAcceptingApplications(),
                teamRequest.getStatus().isPaused(),
                teamRequest.getButtonLabel(),
                teamRequest.getMessengerLabel(),
                teamRequest.getPortfolioPlaceholder(),
                teamRequest.isExperienceLevelEnabled(),
                teamRequest.getExperienceLevelOptionList(),
                teamRequest.isStatusRecoveryByEmailEnabled(),
                "/requests/" + teamRequest.getSlug() + "/apply",
                "/lead/requests/" + teamRequest.getSlug() + "/login",
                teamRequest.getTechnologyTags(),
                teamRequest.getSkillCriteria().stream()
                        .map(criterion -> new WidgetSkillCriterionResponse(criterion.name(), criterion.weight()))
                        .toList()
        );
    }

    @ResponseBody
    @PostMapping(value = "/api/widgets/{slug}/applications", consumes = "application/json", produces = "application/json;charset=UTF-8")
    public ResponseEntity<WidgetApplicationResponse> submitWidgetApplication(
            @PathVariable String slug,
            @Valid @RequestBody ApplicationForm applicationForm,
            BindingResult bindingResult
    ) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        if (!teamRequest.getStatus().isAcceptingApplications()) {
            return ResponseEntity.badRequest().body(new WidgetApplicationResponse(false, null, null, null, null, null, List.of("Заявки сейчас не принимаются.")));
        }
        validateExperienceLevel(teamRequest, applicationForm, bindingResult);
        if (bindingResult.hasErrors()) {
            List<String> errors = bindingResult.getFieldErrors().stream()
                    .map(error -> error.getDefaultMessage() == null ? error.getField() : error.getDefaultMessage())
                    .toList();
            return ResponseEntity.badRequest().body(new WidgetApplicationResponse(false, null, null, null, null, null, errors));
        }

        CandidateApplication application = candidateApplicationService.createApplication(teamRequest, applicationForm);
        return ResponseEntity.ok(new WidgetApplicationResponse(
                true,
                null,
                application.getId(),
                application.getTrackingToken(),
                application.getStatus().name(),
                application.getStatus().getLabel(),
                List.of()
        ));
    }

    @ResponseBody
    @GetMapping(value = "/api/widgets/{slug}/applications/{trackingToken}/status", produces = "application/json;charset=UTF-8")
    public WidgetApplicationStatusResponse applicationStatus(@PathVariable String slug, @PathVariable String trackingToken) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        CandidateApplication application = candidateApplicationService.getByTrackingToken(teamRequest, trackingToken);
        return new WidgetApplicationStatusResponse(
                true,
                application.getStatus().name(),
                application.getStatus().getLabel(),
                application.getFullName(),
                application.getCreatedAtLabel()
        );
    }

    @ResponseBody
    @GetMapping(value = "/api/widgets/{slug}/applications/status-by-email", produces = "application/json;charset=UTF-8")
    public WidgetApplicationStatusResponse applicationStatusByEmail(@PathVariable String slug, @RequestParam String email) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        if (!teamRequest.isStatusRecoveryByEmailEnabled()) {
            return new WidgetApplicationStatusResponse(false, null, null, null, null);
        }

        return candidateApplicationService.findLatestByEmail(teamRequest, email)
                .map(application -> new WidgetApplicationStatusResponse(
                        true,
                        application.getStatus().name(),
                        application.getStatus().getLabel(),
                        application.getFullName(),
                        application.getCreatedAtLabel()
                ))
                .orElseGet(() -> new WidgetApplicationStatusResponse(false, null, null, null, null));
    }

    private void validateExperienceLevel(TeamRequest teamRequest, ApplicationForm applicationForm, BindingResult bindingResult) {
        if (!teamRequest.isExperienceLevelEnabled()) {
            return;
        }

        String experienceLevel = applicationForm.getExperienceLevel();
        if (experienceLevel == null || experienceLevel.isBlank()) {
            bindingResult.rejectValue("experienceLevel", "experienceLevel.required", "Выберите уровень опыта.");
            return;
        }

        if (!teamRequest.getExperienceLevelOptionList().contains(experienceLevel)) {
            bindingResult.rejectValue("experienceLevel", "experienceLevel.invalid", "Выберите вариант из списка.");
        }
    }
}

